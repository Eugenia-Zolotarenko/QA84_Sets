import java.util.Objects;

public class Car implements Comparable<Car>{
    private String model;
    private int year;
    private int regNum;

    public Car(){}

    public Car(String model, int year, int regNum) {
        this.model = model;
        this.year = year;
        this.regNum = regNum;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getRegNum() {
        return regNum;
    }

    public void setRegNum(int regNum) {
        this.regNum = regNum;
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", year=" + year +
                ", regNum=" + regNum +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return regNum == car.regNum;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(regNum);
    }


    @Override
    public int compareTo(Car other) {
        if (this.model.compareToIgnoreCase(other.model) == 0){
            return Integer.compare(this.regNum, other.regNum);
        } else
        return this.model.compareToIgnoreCase(other.model);
    }
}
