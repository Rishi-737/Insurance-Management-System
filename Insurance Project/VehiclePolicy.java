class VehiclePolicy extends Policy {
private String vehicleType;
private int age;
public VehiclePolicy(int id, String name, String type, int age) {
    super(id, name);
    this.vehicleType = type;
    this.age = age;
}
double calculatePremium() {
double base = vehicleType.equalsIgnoreCase("car") ? 5000 : 3000;
    return base + (age * 200);
    }
}