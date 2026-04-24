import java.util.Objects;

public class Telephone {
    private String areaCode;
    protected String localNumber;
    public final int MIN_CODE_LENGTH = 2;
    public final int MAX_CODE_LENGTH = 3;

    public Telephone(String wholeNumber){
        this.areaCode = wholeNumber.substring(0,2);
        this.localNumber = wholeNumber.substring(2);
    }

    public Telephone(String areaCode, String localNumber) {
        if (areaCode.length()<MIN_CODE_LENGTH || areaCode.length()>MAX_CODE_LENGTH){
            throw new RuntimeException("NO JALA");
        } else {
            this.areaCode = areaCode;
            this.localNumber = localNumber;
        }
    }

    public String getAreaCode() {
        return areaCode;
    }

    public String getLocalNumber() {
        return localNumber;
    }

    public String getWholeNumber(){
        return this.areaCode + this.localNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Telephone telephone = (Telephone) o;
        return MIN_CODE_LENGTH == telephone.MIN_CODE_LENGTH && MAX_CODE_LENGTH == telephone.MAX_CODE_LENGTH && Objects.equals(areaCode, telephone.areaCode) && Objects.equals(localNumber, telephone.localNumber);
    }

    @Override
    public String toString() {
        return String.format("(%s)%s",this.areaCode,this.localNumber);
    }
}
