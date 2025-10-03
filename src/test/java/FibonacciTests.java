import org.junit.jupiter.api.*;

public class FibonacciTests {


    @Test
    public void FibOf5(){
        int test = Fibonacci.fibonacci(5);
        Assertions.assertEquals(5, test);
    }

    @Test
    public void FibOf10(){
        int test = Fibonacci.fibonacci(10);
        Assertions.assertEquals(55, test);
    }

    @Test
    public void FibOf13(){
        int test = Fibonacci.fibonacci(13);
        Assertions.assertEquals(233, test);
    }

    @Test
    public void FibOf21(){
        int test = Fibonacci.fibonacci(21);
        Assertions.assertEquals(10946, test);
    }

    @Test
    public void FibOf30(){
        int test = Fibonacci.fibonacci(30);
        Assertions.assertEquals(832040, test);
    }

}
