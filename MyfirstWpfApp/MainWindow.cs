using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;
using System.Windows;

namespace MyfirstWpfApp;

/// <summary>
/// Interaction logic for MainWindow.xaml
/// </summary>
public partial class MainWindow : Window
{
    public MainWindow()
    {
        InitializeComponent();
    }
    // private void MyButton_Click(object sender, RoutedEventArgs e)
    // {
    //     //this.Title = "Naya Title!";
    //     MessageBox.Show("Button clicked!");
    // }
    private void LoginButton_Click(object sender, RoutedEventArgs e)
{
    string username = UsernameBox.Text;
    string password = PasswordBox.Password;
    MessageBox.Show($"Username: {username}\nPassword length: {password.Length}");
}
}