.PHONY: init create-schema run

init:
	docker-compose up -d

run-promotions:
	cd promotion_services && mvn spring-boot:run

run-referencement:
	cd referencement_services && mvn spring-boot:run

start: init create-schema
ifdef SERVICE
	$(MAKE) run-$(SERVICE)
else
	@echo "Merci de spécifier le service à lancer via SERVICE=promotions ou SERVICE=referencement"
	@echo "Exemple : make start SERVICE=promotions"
endif