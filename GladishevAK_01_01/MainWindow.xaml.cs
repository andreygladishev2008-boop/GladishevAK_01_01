using System;
using System.Globalization;
using System.Windows;

namespace GladishevAK_01_01
{
    /// <summary>
    /// Логика взаимодействия для MainWindow.xaml.
    /// Демонстрирует ввод и вывод информации об объектах базового класса и класса-потомка.
    /// </summary>
    public partial class MainWindow : Window
    {
        public MainWindow()
        {
            InitializeComponent();
        }

        /// <summary>
        /// Создаёт объект базового класса и выводит информацию о нём.
        /// </summary>
        private void BaseButton_Click(object sender, RoutedEventArgs e)
        {
            try
            {
                Product product = new Product(
                    BaseNameBox.Text,
                    ReadNumber(BaseProteinBox.Text, "Белки"),
                    ReadNumber(BaseCarbsBox.Text, "Углеводы"));

                OutputBox.Text = product.GetInfo();
            }
            catch (Exception ex)
            {
                ShowError(ex);
            }
        }

        /// <summary>
        /// Создаёт объект класса-потомка и выводит информацию о нём.
        /// </summary>
        private void DerivedButton_Click(object sender, RoutedEventArgs e)
        {
            try
            {
                FatProduct product = new FatProduct(
                    DerivedNameBox.Text,
                    ReadNumber(DerivedProteinBox.Text, "Белки"),
                    ReadNumber(DerivedCarbsBox.Text, "Углеводы"),
                    ReadNumber(DerivedFatBox.Text, "Жиры"));

                OutputBox.Text = product.GetInfo();
            }
            catch (Exception ex)
            {
                ShowError(ex);
            }
        }

        /// <summary>
        /// Преобразует введённый текст в число. Запятая и точка считаются разделителем дробной части.
        /// </summary>
        private static double ReadNumber(string text, string fieldName)
        {
            double value;
            string normalized = (text ?? string.Empty).Replace(',', '.');

            if (!double.TryParse(normalized, NumberStyles.Any, CultureInfo.InvariantCulture, out value))
            {
                throw new FormatException(string.Format(
                    "Поле «{0}» должно содержать число.", fieldName));
            }

            return value;
        }

        /// <summary>
        /// Показывает сообщение об ошибке пользователю.
        /// </summary>
        private static void ShowError(Exception ex)
        {
            MessageBox.Show(ex.Message, "Ошибка", MessageBoxButton.OK, MessageBoxImage.Warning);
        }
    }
}
