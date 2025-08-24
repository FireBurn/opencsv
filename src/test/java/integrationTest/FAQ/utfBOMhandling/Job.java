package integrationTest.FAQ.utfBOMhandling;

import com.opencsv.bean.CsvBindByName;

public class Job {
    // fields that describe a job object
    @CsvBindByName
    private double a;

    @CsvBindByName
    private double p;

    public Job(double a, double p) {
        this.a = a;
        this.p = p;
    }

    public Job() {
        a = 0.0;
        p = 0.0;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getP() {
        return p;
    }

    public void setP(double p) {
        this.p = p;
    }

    @Override
    public String toString() {
        return "job{" +
                "a=" + a +
                ", p=" + p +
                '}';
    }
}
