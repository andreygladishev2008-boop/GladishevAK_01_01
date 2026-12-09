using System;

namespace GladishevAK_01_01
{
    /// Базовый класс "Продукт питания".
    /// Хранит название продукта, количество белка и количество углеводов (в граммах).
    public class Product
    {
        private string _name;
        private double _protein;
        private double _carbs;

        /// Название продукта. Не может быть пустым.
        public string Name
        {
            get { return _name; }
            set
            {
                if (string.IsNullOrWhiteSpace(value))
                {
                    throw new ArgumentException("Название продукта не может быть пустым.", nameof(value));
                }

                _name = value;
            }
        }

        /// Количество белка в продукте, г. Значение не может быть отрицательным.
        public double Protein
        {
            get { return _protein; }
            set
            {
                if (value < 0)
                {
                    throw new ArgumentOutOfRangeException(nameof(value),"Количество белка не может быть отрицательным.");
                }

                _protein = value;
            }
        }

        /// Количество углеводов в продукте, г. Значение не может быть отрицательным.
        public double Carbs
        {
            get { return _carbs; }
            set
            {
                if (value < 0)
                {
                    throw new ArgumentOutOfRangeException(nameof(value),"Количество углеводов не может быть отрицательным.");
                }

                _carbs = value;
            }
        }

        /// Создаёт объект "Продукт питания".
        /// name - Название продукта
        /// protein - Количество белка, г.
        /// carbs - Количество углеводов, г.
        public Product(string name, double protein, double carbs)
        {
            Name = name;
            Protein = protein;
            Carbs = carbs;
        }

        /// Качество объекта Q = углеводы * 8 + белок * 5.
        /// Метод виртуальный, чтобы класс-потомок мог его перекрыть.
        public virtual double Q()
        {
            return Carbs * 8 + Protein * 5;
        }

        /// Возвращает текстовое описание объекта.
        public virtual string GetInfo()
        {
            return string.Format("Продукт: {0}; белки: {1:F2} г; углеводы: {2:F2} г; Q = {3:F2}",Name, Protein, Carbs, Q());
        }

        /// Текстовое представление объекта (используется при выводе).
        public override string ToString()
        {
            return GetInfo();
        }
    }
}
