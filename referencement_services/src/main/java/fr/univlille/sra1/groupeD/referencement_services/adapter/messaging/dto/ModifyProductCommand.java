package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;

public record ModifyProductCommand(Long id, ProductRequest body) {}