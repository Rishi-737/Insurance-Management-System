abstract class Policy {
private int policyId;
private String name;
public Policy(int policyId,String name){
    this.policyId=policyId;
    this.name=name;
}
public int getPolicyId(){
    return policyId;
}
public String getname(){
    return name;
}
abstract double calculatePremium();

    double calculatePremium(double discount) {
        return calculatePremium() - discount;
    }
}