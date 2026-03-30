package calculate;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    @Test
    public void testPushNumber() {
        Context context = new Context();
        PushCommand cmd = new PushCommand();
        cmd.setArgs(new String[]{"PUSH", "5"});
        cmd.execute(context);

        assertEquals(5.0, context.peek(), 0.0001);
    }

    @Test
    public void testPushDouble() {
        Context context = new Context();
        PushCommand cmd = new PushCommand();
        cmd.setArgs(new String[]{"PUSH", "3.14"});
        cmd.execute(context);

        assertEquals(3.14, context.peek(), 0.0001);
    }

    @Test
    public void testAdd() {
        Context context = new Context();

        PushCommand c1 = new PushCommand();
        c1.setArgs(new String[]{"PUSH", "2"});
        c1.execute(context);

        PushCommand c2 = new PushCommand();
        c2.setArgs(new String[]{"PUSH", "3"});
        c2.execute(context);

        new AddCommand().execute(context);

        assertEquals(5.0, context.peek(), 0.0001);
    }

    @Test
    public void testSub() {
        Context context = new Context();

        PushCommand c1 = new PushCommand();
        c1.setArgs(new String[]{"PUSH", "5"});
        c1.execute(context);

        PushCommand c2 = new PushCommand();
        c2.setArgs(new String[]{"PUSH", "3"});
        c2.execute(context);

        new SubCommand().execute(context);

        assertEquals(2.0, context.peek(), 0.0001);
    }

    @Test
    public void testMul() {
        Context context = new Context();

        PushCommand c1 = new PushCommand();
        c1.setArgs(new String[]{"PUSH", "4"});
        c1.execute(context);

        PushCommand c2 = new PushCommand();
        c2.setArgs(new String[]{"PUSH", "3"});
        c2.execute(context);

        new MulCommand().execute(context);

        assertEquals(12.0, context.peek(), 0.0001);
    }

    @Test
    public void testDiv() {
        Context context = new Context();

        PushCommand c1 = new PushCommand();
        c1.setArgs(new String[]{"PUSH", "10"});
        c1.execute(context);

        PushCommand c2 = new PushCommand();
        c2.setArgs(new String[]{"PUSH", "2"});
        c2.execute(context);

        new DivCommand().execute(context);

        assertEquals(5.0, context.peek(), 0.0001);
    }

    @Test
    public void testSqrt() {
        Context context = new Context();

        PushCommand cmd = new PushCommand();
        cmd.setArgs(new String[]{"PUSH", "9"});
        cmd.execute(context);

        new SQRTCommand().execute(context);

        assertEquals(3.0, context.peek(), 0.0001);
    }

    @Test
    public void testDefineAndPush() {
        Context context = new Context();

        DefineCommand define = new DefineCommand();
        define.setArgs(new String[]{"DEFINE", "a", "4"});
        define.execute(context);

        PushCommand push = new PushCommand();
        push.setArgs(new String[]{"PUSH", "a"});
        push.execute(context);

        assertEquals(4.0, context.peek(), 0.0001);
    }

    @Test(expected = RuntimeException.class)
    public void testDivisionByZero() {
        Context context = new Context();

        PushCommand c1 = new PushCommand();
        c1.setArgs(new String[]{"PUSH", "10"});
        c1.execute(context);

        PushCommand c2 = new PushCommand();
        c2.setArgs(new String[]{"PUSH", "0"});
        c2.execute(context);

        new DivCommand().execute(context);
    }

    @Test(expected = RuntimeException.class)
    public void testPopEmptyStack() {
        Context context = new Context();
        new PopCommand().execute(context);
    }

    @Test(expected = RuntimeException.class)
    public void testUndefinedVariable() {
        Context context = new Context();

        PushCommand cmd = new PushCommand();
        cmd.setArgs(new String[]{"PUSH", "x"});
        cmd.execute(context);
    }

    @Test
    public void testMultipleOperations() {
        Context context = new Context();

        PushCommand c1 = new PushCommand();
        c1.setArgs(new String[]{"PUSH", "2"});
        c1.execute(context);

        PushCommand c2 = new PushCommand();
        c2.setArgs(new String[]{"PUSH", "3"});
        c2.execute(context);

        new AddCommand().execute(context);

        PushCommand c3 = new PushCommand();
        c3.setArgs(new String[]{"PUSH", "4"});
        c3.execute(context);

        new MulCommand().execute(context);

        assertEquals(20.0, context.peek(), 0.0001);
    }
}