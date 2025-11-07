// See https://aka.ms/new-console-template for more information
// Console.WriteLine("Hello, World!");
using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;

namespace KunAlgorithm
{
    // Logger - tylko po to, żeby coś logować
    public static class Logger
    {
        public static void Log(string message)
        {
            Console.ForegroundColor = ConsoleColor.Cyan;
            Console.WriteLine($"[LOG {DateTime.Now}] {message}");
            Console.ResetColor();
        }
    }

    // Wyjątek, bo czemu nie
    public class InvalidAnswerException : Exception
    {
        public InvalidAnswerException(string msg) : base(msg) { }
    }

    // Interfejs pytania
    public interface IQuestionStrategy
    {
        bool AskQuestion();
    }

    // Konkretna strategia
    public class KunQuestionStrategy : IQuestionStrategy
    {
        public bool AskQuestion()
        {
            Console.WriteLine("Boisz się Kunia? (TAK/NIE)");
            string input = Console.ReadLine()?.Trim().ToUpper();

            if (input == "TAK") return true;
            else if (input == "NIE") return false;
            else throw new InvalidAnswerException("Odpowiedź musi być TAK albo NIE.");
        }
    }

    // Fabryka strategii
    public static class StrategyFactory
    {
        public static IQuestionStrategy CreateStrategy(string strategyName)
        {
            // Dla memicznej rozbudowy - dynamiczne ładowanie klasy przez nazwę
            var type = Assembly.GetExecutingAssembly()
                .GetTypes()
                .FirstOrDefault(t => t.Name.Equals(strategyName, StringComparison.OrdinalIgnoreCase));

            if (type == null || !typeof(IQuestionStrategy).IsAssignableFrom(type))
                throw new ArgumentException("Nieprawidłowa strategia.");

            return (IQuestionStrategy)Activator.CreateInstance(type)!;
        }
    }

    // Obsługa wyniku
    public class ResultHandler
    {
        public delegate void EndDelegate();

        public event EndDelegate? OnEnd;

        public void HandleResult(bool scared)
        {
            if (scared)
            {
                Logger.Log("Użytkownik boi się Kunia. Zakończono.");
                OnEnd?.Invoke();
            }
            else
            {
                Logger.Log("Użytkownik NIE boi się Kunia. Pytanie zostanie powtórzone.");
            }
        }
    }

    // Główna logika programu
    public class KunApp
    {
        private readonly IQuestionStrategy _strategy;
        private readonly ResultHandler _handler;

        public KunApp(IQuestionStrategy strategy, ResultHandler handler)
        {
            _strategy = strategy;
            _handler = handler;
        }

        public void Run()
        {
            bool continueLoop = true;

            _handler.OnEnd += () => continueLoop = false;

            while (continueLoop)
            {
                try
                {
                    bool answer = _strategy.AskQuestion();
                    _handler.HandleResult(answer);
                }
                catch (InvalidAnswerException ex)
                {
                    Logger.Log($"Błąd: {ex.Message}");
                }
                catch (Exception ex)
                {
                    Logger.Log($"Nieoczekiwany wyjątek: {ex.Message}");
                    continueLoop = false;
                }
            }
        }
    }

    // Program Main
    class Program
    {
        static void Main(string[] args)
        {
            Logger.Log("Program KunApp wystartował...");

            try
            {
                IQuestionStrategy strategy = StrategyFactory.CreateStrategy("KunQuestionStrategy");
                var handler = new ResultHandler();
                var app = new KunApp(strategy, handler);

                app.Run();
            }
            catch (Exception ex)
            {
                Logger.Log($"Fatalny błąd: {ex.Message}");
            }

            Logger.Log("Program zakończony.");
        }
    }
}

