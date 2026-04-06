class LifePolicy extends Policy {
private int age;
private double sumAssured;

public LifePolicy(int id, String name, int age, double sum) {
    super(id, name);
    this.age = age;
    this.sumAssured = sum;
}
double calculatePremium() {
    return (sumAssured * 0.04) + (age * 120);
    }
}