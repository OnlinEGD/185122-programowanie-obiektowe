package lab07;

public class Main
{
    public static void main(String[] args)
    {
        BankAccount b1 = new BankAccount("Daniel");
        BankAccount.Transaction t1 = b1.new Transaction();

        BankAccount b2 = new BankAccount("Sobczyk");
        BankAccount.Transaction t2 = b2.new Transaction();

        t1.print();
        t2.print();

        Company c1 = new Company("Jakub");
        Company.Department d1 = c1.new Department("Szewczenko");
        d1.printNames();
    }

    void validateNames(String[] names)
    {
        class NameValidator
        {
            public boolean isValidate(String name)
            {
                if(name.isEmpty())
                {
                    return false;
                }
                if(name == null)
                {
                    return false;
                }
                return name.length() >= 3;
            }
        }
        NameValidator nameValidator = new NameValidator();
        for (String name: names)
        {
            System.out.println(nameValidator.isValidate(name));
        }
    }
}
