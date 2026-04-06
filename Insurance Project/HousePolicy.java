class HousePolicy extends Policy {
private double propertyValue;
public HousePolicy(int id, String name, double value) {
    super(id, name);
    this.propertyValue = value;
}

double calculatePremium() {
    return propertyValue * 0.02;
    }
}