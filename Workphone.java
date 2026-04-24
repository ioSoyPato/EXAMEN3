import java.util.Objects;

public class Workphone extends Telephone{
    protected int countryCode = 0;
    private int extension = 0;

    public int MIN_CODE_LENGTH = 0;
    public int MAX_CODE_LENGTH = 1_000;


    public Workphone(String wholeNumber, int extension, int countryCode){
        super(wholeNumber);
        if (countryCode > this.MAX_CODE_LENGTH || countryCode < this.MIN_CODE_LENGTH){
            throw new RuntimeException("No JALA");
        }

        this.extension = extension;
        this.countryCode = countryCode;
    }

    public Workphone(Telephone telephone, int extension, int countryCode){
        super(telephone.getAreaCode(), telephone.getLocalNumber());
        if (countryCode > this.MAX_CODE_LENGTH || countryCode < this.MIN_CODE_LENGTH){
            throw new RuntimeException("No JALA");
        }
        this.extension = extension;
        this.countryCode = countryCode;
    }

    public int getExtension() {
        return extension;
    }

    public int getCountryCode() {
        return countryCode;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Workphone workphone = (Workphone) o;
        return countryCode == workphone.countryCode && extension == workphone.extension && MIN_CODE_LENGTH == workphone.MIN_CODE_LENGTH && MAX_CODE_LENGTH == workphone.MAX_CODE_LENGTH;
    }

    @Override
    public String toString() {
        if (this.extension == 0){
            if (this.countryCode == 0){
                return String.format("(%s)%s",super.getAreaCode(), super.getLocalNumber());
            }
            return String.format("+%d (%s)%s",countryCode, super.getAreaCode(), super.getLocalNumber());
        }
        if (this.countryCode == 0){
            return String.format("(%s)%s, Ext. %d",super.getAreaCode(), super.getLocalNumber(),extension);
        }

        return String.format("+%d (%s)%s, Ext. %d", countryCode,super.getAreaCode(), super.getLocalNumber(),extension);
    }
}
