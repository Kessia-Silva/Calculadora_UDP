

public class Calculadora{
    private double num1, num2;
    private char op;

    public double getNum1() {
        return num1;
    }

    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public double getNum2() {
        return num2;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    public char getOp() {
        return op;
    }

    public void setOp(char op) {
        this.op = op;
    }

    private double adicao(){
        return getNum1() + getNum2();
    }

    private double subtracao(){
        return getNum1() - getNum2();
    }

    private double multiplicacao(){
        return getNum1() * getNum2();
    }

    private double divisao(){
        if (this.getNum2() != 0) {
            return this.getNum1() / this.getNum2();
        }else{
            return Double.POSITIVE_INFINITY;
        }
    }

    public void atribuir(double num1, double num2, char op){
        this.setNum1(num1);
        this.setNum2(num2);
        this.setOp(op);
    }

    public double calcular(){
        double resultado = 0;

        switch (this.getOp()) {
            case '+':
                resultado = this.adicao();
                break;

            case '-': 
                resultado = this.subtracao();
                break;
            
                case '*':
                resultado = this.multiplicacao();
                break;

                case '/':
                resultado = this.divisao();
                break;

            default:
                throw new AssertionError();
        }
        return resultado;

    }

   

    
}