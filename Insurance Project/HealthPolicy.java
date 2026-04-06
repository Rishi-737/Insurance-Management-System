class HealthPolicy extends Policy {
private int age;
private boolean disease;
public HealthPolicy(int id, String name, int age, boolean disease) {
    super(id, name);
    this.age = age;
    this.disease = disease;
}
double calculatePremium() {
    double base = 4000;
    if (disease) {
        base += 2500;
    }
    return base + (age * 60);
    }
}