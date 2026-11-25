package lab07;

public class Company {
    String name;

    public Company(String name) {
        this.name = name;
    }

    public class Department
    {
        public Department(String name) {
            this.name = name;
        }

        String name;

        void printNames()
        {
            System.out.println(this.name);
            System.out.println(Company.this.name);
        }
    }

}
