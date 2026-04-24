public class Vector extends Matrix{

    public Vector() {
        super(3, 1);
    }

    public Vector(int length) {
        super(length, 0);
    }

    public Vector(int length, int dummy) {
        super(0, length);
    }

    public int length(){
        return Math.max(super.getMatrix()[0].length, super.getMatrix().length);
    }

    public void set(int row, double value) {
        if (super.getMatrix()[0].length > super.getMatrix().length){
            super.set(0,row,value);
        }

        super.set(row ,0, value);
    }

    public double magnitud(){
        boolean isColumnVector = false;
        double magnitud = 0;
        if (super.getMatrix()[0].length > super.getMatrix().length){
            isColumnVector = true;
        }

        if (!isColumnVector){
            for (int i = 0; i < super.getMatrix().length; i++){
                magnitud += Math.pow(super.getMatrix()[i][0],2);
            }
        }

        if (isColumnVector){
            for (int i = 0; i < super.getMatrix()[0].length; i++){
                magnitud += Math.pow(super.getMatrix()[0][i],2);
            }
        }

        return magnitud;
    }

    public double get(int row){

        if (super.getMatrix()[0].length > super.getMatrix().length){
            return super.getMatrix()[0][row];
        }

        return super.getMatrix()[row][0];
    }

    @Override
    public String toString() {
        boolean isColumnVector = false;
        if (super.getMatrix()[0].length > super.getMatrix().length){
            isColumnVector = true;
        }

        StringBuilder sb = new StringBuilder();
        if (!isColumnVector){
            sb.append("[ ");
            for (int i = 0; i < super.getMatrix().length; i++){
                sb.append(super.getMatrix()[i][0]);
                sb.append(" ");
            }
            sb.append("]");
        }

        if (isColumnVector){
            sb.append("[ ");
            for (int i = 0; i < super.getMatrix().length; i++){
                sb.append(super.getMatrix()[i][0]);
                sb.append(" ");
            }
            sb.append("] T");
        }

        return sb.toString();
    }
}
