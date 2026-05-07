# Creation Demande

Table:
- demande:
  - id
  - reference
  - nom_client
  - lieu

- statut:
  - id
  - label

- demande_statut:
  - id
  - id_demande
  - id_statut
  - date

/ -> home.jsp
  - Acceuil: 
    - bouton "Creer une demande" --> /demandes/new 
    - bouton "voir liste des demandes" --> GET /demandes

GET /demandes/new -> demande/form.jsp
    - Formulaire -> POST /demandes
      - dropdownlist client exstant OU bouton creer client avec les champ client necessaire (dans base)
      - nom lieu input text
      - date input date avec heure et minutes - autofilled with today's date
      - dropdowlist des Communes 
      - bouton "creer la demande"

POST /demandes:
    - save()
    - String reference = genererReference(saved.getNomClient(), saved.getId());
    - saved.setReference()
    - update()

GET /demandes: -> demande/list.jsp
    - lister les Demandes (avec statuts): get the last statut


Architecture MVC:
    - models:
      - Demande.java
        - attributs de base 
        - Join Column List<DemandeStatut>
  
      - Statut.java
        - attributs de base 
        - Join Column List<DemandeStatut>

      - DemandeStatut.java:
       @Entity
            public class DemandeStatut {

                @Id
                @GeneratedValue
                private Long id;

                @ManyToOne
                @JoinColumn(name = "id_demande")
                private Demande demande;

                @ManyToOne
                @JoinColumn(name = "id_statut")
                private Statut statut;

                private LocalDateTime date;
            }

    - repositories:
      - DemandeRepository.java:
        - getLastStatutOf(Demande demande)

    - services:
      - DemandeServices.java:
        - toutes fonction CRUD sauf save()
        - fonction genererReference(saved.getNomClient(), saved.getId()) --> return NomClient + id
        - fonction save(Demande demande):
          - Demande d = save()
          - String newRef = genererRefeference(d)
          - d.setReference(newRef)
          - update(d)
        - fonction call DemaneRepository.getLastStatuOf(Demande demande)

    - controllers:
      - HomeController:
        - / --> return view home.

      - DemandeController:
        - /demandes/new, GET /demandes, POST /demandes

Est ce que les noms des fichiers est bon ?
Je ne met pas created at dans statut
Quel autres choses est critques ? 

