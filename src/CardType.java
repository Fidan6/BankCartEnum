import static java.lang.constant.DirectMethodHandleDesc.Kind.VIRTUAL;

public enum CardType {
    DEBIT(20,"Gundelik istifade ucun nezerde tutulub"),
    CREDIT(50,"Kredit limiti olan kart"),
    VIRTUAL(0,"Onlayn odenis ucundu"),
    PREMIUM(150,"Xususi cashback ve xidmet paketleri teklif edir");

    private int annualFee;
    private String description;

    CardType(int annualFee, String description) {
        this.annualFee = annualFee;
        this.description = description;
    }

    public int getAnnualFee() {
        return annualFee;
    }

    public String getDescription() {
        return description;
    }


    public static void handleInfo(CardType cardType) {

        switch (cardType) {
            case CardType.DEBIT:
                System.out.println("Kart tipi: DEBIT");
                System.out.println("İllik xidmət haqqı: " + cardType.getAnnualFee());
                System.out.println("Təsvir: " + cardType.getDescription());
                break;

            case CardType.CREDIT:
                System.out.println("Kart tipi: CREDIT");
                System.out.println("İllik xidmət haqqı: " + cardType.getAnnualFee());
                System.out.println("Təsvir: " + cardType.getDescription());
                break;

            case VIRTUAL:
                System.out.println("Kart tipi: VIRTUAL");
                System.out.println("İllik xidmət haqqı: " + cardType.getAnnualFee());
                System.out.println("Təsvir: " + cardType.getDescription());
                break;

            case CardType.PREMIUM:
                System.out.println("Kart tipi: PREMIUM");
                System.out.println("İllik xidmət haqqı: " + cardType.getAnnualFee());
                System.out.println("Təsvir: " + cardType.getDescription());
                break;
        }
    }
}
