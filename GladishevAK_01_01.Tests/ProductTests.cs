using System;
using Microsoft.VisualStudio.TestTools.UnitTesting;

namespace GladishevAK_01_01.Tests
{
    /// <summary>
    /// Модульные тесты для базового класса Product.
    /// </summary>
    [TestClass]
    public class ProductTests
    {
        private const double Delta = 0.01;

        [TestMethod]
        public void Q_Calculation()
        {
            // Проверяет расчёт Q: 20 * 8 + 10 * 5 = 210.
            Product product = new Product("Хлеб", 10, 20);

            Assert.AreEqual(210.0, product.Q(), Delta);
        }

        [TestMethod]
        public void Q_Fractional()
        {
            // Проверяет расчёт Q с дробными значениями: 3.5 * 8 + 2.5 * 5 = 40.5.
            Product product = new Product("Сыр", 2.5, 3.5);

            Assert.AreEqual(40.5, product.Q(), Delta);
        }

        [TestMethod]
        public void Q_Zero()
        {
            // Проверяет, что при нулевых значениях Q равно нулю.
            Product product = new Product("Вода", 0, 0);

            Assert.AreEqual(0.0, product.Q(), Delta);
        }

        [TestMethod]
        public void GetInfo_Name()
        {
            // Проверяет, что вывод информации содержит название продукта.
            Product product = new Product("Гречка", 12.6, 62.1);

            StringAssert.Contains(product.GetInfo(), "Гречка");
        }

        [TestMethod]
        public void ToString_GetInfo()
        {
            // Проверяет, что ToString возвращает тот же текст, что и GetInfo.
            Product product = new Product("Овсянка", 13, 60);

            Assert.AreEqual(product.GetInfo(), product.ToString());
        }

        [TestMethod]
        public void NegativeProtein()
        {
            // Проверяет, что отрицательное количество белка вызывает исключение.
            Assert.ThrowsException<ArgumentOutOfRangeException>(() => new Product("Продукт", -1, 10));
        }

        [TestMethod]
        public void NegativeCarbs()
        {
            // Проверяет, что отрицательное количество углеводов вызывает исключение.
            Assert.ThrowsException<ArgumentOutOfRangeException>(() => new Product("Продукт", 10, -1));
        }

        [TestMethod]
        public void EmptyName()
        {
            // Проверяет, что пустое название продукта вызывает исключение.
            Assert.ThrowsException<ArgumentException>(() => new Product("   ", 10, 10));
        }
    }
}
