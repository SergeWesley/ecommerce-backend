package fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request;

import java.util.Date;

public class OrderAdjustmentRequest {
    public String productReference;
    public int qty;
    public Date withdrawalDate; // required for RETURNED
    public Action action; // REFUSED or RETURNED

    public enum Action {
        REFUSED,
        RETURNED
    }
}

