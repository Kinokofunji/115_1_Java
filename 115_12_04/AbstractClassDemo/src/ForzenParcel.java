public class ForzenParcel extends Parcel {
    private int extraFee;

    public ForzenParcel(String name, int weight, int extraFee) {
        super(name, weight);
        this.extraFee = extraFee;
    }

    @Override
    protected int ratePerKg() {
        return 50;
    }

    @Override
    public int fee() {
        return super.fee() + extraFee;
    }
}
