using System;
using Microsoft.VisualStudio.TestTools.UnitTesting;

namespace GladishevAK_01_01.Tests
{
    /// <summary>
    /// Модульные тесты для класса-потомка FatProduct.
    /// Q базового продукта ("Творог", 20, 10) = 10 * 8 + 20 * 5 = 180.
    /// </summary>
    [TestClass]
    public class FatProductTests
    {
        private const double Delta = 0.01;

        [TestMethod]
        public void Qp_ZeroFat()
        {
            // Проверяет первую формулу при P = 0: 180 * 1.2 = 216.
            FatProduct product = new FatProduct("Творог", 20, 10, 0);

            Assert.AreEqual(216.0, product.Qp(), Delta);
        }

        [TestMethod]
        public void Qp_Fat10()
        {
            // Проверяет первую формулу при P = 10: 180 * 1.2 + 10 * 9 = 306.
            FatProduct product = new FatProduct("Творог", 20, 10, 10);

            Assert.AreEqual(306.0, product.Qp(), Delta);
        }

        [TestMethod]
        public void Qp_Fat20()
        {
            // Проверяет границу диапазона P = 20: 180 * 1.2 + 20 * 9 = 396.
            FatProduct product = new FatProduct("Творог", 20, 10, 20);

            Assert.AreEqual(396.0, product.Qp(), Delta);
        }

        [TestMethod]
        public void Qp_Fat25()
        {
            // Проверяет вторую формулу при P > 20: 180 * 1.5 + 25 * 10 = 520.
            FatProduct product = new FatProduct("Творог", 20, 10, 25);

            Assert.AreEqual(520.0, product.Qp(), Delta);
        }

        [TestMethod]
        public void Qp_EqualsQ()
        {
            // Проверяет, что перекрытый Q возвращает то же значение, что и Qp.
            FatProduct product = new FatProduct("Сыр", 25, 2, 30);

            Assert.AreEqual(product.Qp(), product.Q(), Delta);
        }

        [TestMethod]
        public void Polymorphism()
        {
            // Проверяет полиморфизм: через ссылку Product вызывается перекрытый Q.
            Product product = new FatProduct("Творог", 20, 10, 10);

            Assert.AreEqual(306.0, product.Q(), Delta);
        }

        [TestMethod]
        public void Inheritance()
        {
            // Проверяет, что FatProduct является наследником Product.
            FatProduct product = new FatProduct("Творог", 20, 10, 10);

            Assert.IsInstanceOfType(product, typeof(Product));
        }

        [TestMethod]
        public void NegativeFat()
        {
            // Проверяет, что отрицательное количество жиров (P < 0) вызывает исключение.
            Assert.ThrowsException<ArgumentOutOfRangeException>(() => new FatProduct("Творог", 20, 10, -1));
        }

        [TestMethod]
        public void GetInfo_Fat()
        {
            // Проверяет, что вывод информации содержит данные о жирах и Qp.
            FatProduct product = new FatProduct("Творог", 20, 10, 10);

            StringAssert.Contains(product.GetInfo(), "жиры");
            StringAssert.Contains(product.GetInfo(), "Qp");
        }
    }
}
