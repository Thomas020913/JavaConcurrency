import ThreadBasis.InterruptedExceptionExp;
import ThreadBasis.ThreadCreate;
import ThreadBasis.ThreadLocalBasis;

void main() throws ExecutionException, InterruptedException {
    ThreadCreate.RunnableImpl();
    ThreadCreate.CallableImpl();
    ThreadCreate.ThreadExtend();
    InterruptedExceptionExp.testInterreption();
    ThreadLocalBasis.test();
}
