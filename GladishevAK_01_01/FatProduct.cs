using System;

namespace GladishevAK_01_01
{
    /// <summary>
    /// Класс-потомок "Продукт с жирами".
    /// Дополнительное поле P — количество жиров в продукте (г), P >= 0.
    /// </summary>
    public class FatProduct : Product
    {
        private double _fat;

        /// <summary>
        /// Количество жиров в продукте, г (поле P). Значение не может быть отрицательным.
        /// </summary>
        public double Fat
        {
            get { return _fat; }
            set
            {
                if (value < 0)
                {
                    throw new ArgumentOutOfRangeException(nameof(value),
                        "Количество жиров не может быть отрицательным.");
                }

                _fat = value;
            }
        }

        /// <summary>
        /// Создаёт объект "Продукт с жирами".
        /// </summary>
        /// <param name="name">Название продукта.</param>
        /// <param name="protein">Количество белка, г.</param>
        /// <param name="carbs">Количество углеводов, г.</param>
        /// <param name="fat">Количество жиров, г (P).</param>
        public FatProduct(string name, double protein, double carbs, double fat): base(name, protein, carbs)
        {
            Fat = fat;
        }

        /// <summary>
        /// Качество объекта-потомка (Qp) перекрывает метод Q базового класса:
        /// Qp = Q * 1.2 + P * 9,  если 0 &lt;= P &lt;= 20;
        /// Qp = Q * 1.5 + P * 10, если P &gt; 20.
        /// </summary>
        public override double Q()
        {
            double baseQuality = base.Q();

            if (Fat <= 20)
            {
                return baseQuality * 1.2 + Fat * 9;
            }

            return baseQuality * 1.5 + Fat * 10;
        }

        /// <summary>
        /// Имя функции из задания — Qp. Возвращает качество объекта-потомка.
        /// </summary>
        public double Qp()
        {
            return Q();
        }

        /// <summary>
        /// Возвращает текстовое описание объекта-потомка.
        /// </summary>
        public override string GetInfo()
        {
            return string.Format(
                "Продукт с жирами: {0}; белки: {1:F2} г; углеводы: {2:F2} г; жиры: {3:F2} г; Q = {4:F2}; Qp = {5:F2}",
                Name, Protein, Carbs, Fat, base.Q(), Qp());
        }
    }
}
