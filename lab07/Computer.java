package lab07;

public class Computer
{
    private String model;
    static class Specifications
    {
        int ramGb;
        int diskGb;
        String processor;

        public void print()
        {
            // System.out.println(model); -- w klasie statycznej wewnętrznej nie można odwołać się do prywatnych pól klasy zewnętrznej
        }
    }
}

