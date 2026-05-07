
tape 1: identifier entite et caracteristiques.

Entity:
Client: anarana adresse contact
Demande: Ref date client, nom_lieu, commune, Statut
Statut: libelle 
Rgion: libelle
District: libelle
Commune: libelle    

ETape 2:  relation entre entite

Commune d'une demande --> table commune
Statut demande --> table statut
Client demande ---> table client

Demande dans Client --> Client dans demande. relaiton bijective

Etape 3: identification cardinalite  (OnetoManny,...)

Client - Demande:
Demand  peut avoir plus d'1 client ? Non --> demande (One) --> client (One)
Client peut avoir plus d'1 demande ? Oui --> client (ONe) --> demandes (Many)

Client a beacoup de demandes (Many) et demande n a qu un seul client:
table client (Many) n a rien
table demande a FK (id client)

Disrict (One) FK - Communes (Many)
Region (One) FK - District (Many)

Demande (Many) --> Statut (Many) (date): meme demenade mais different etat --> utilise une table d'association (demande_statut)

table demande_statut:
    info additionel


Denormalisation --> mettre solde dans compte (solde courant) --> performance (si beaucoup de donnee)

Faire normalisation (ne pas mettre de current mais join)

CRUD demande 

donnees de test excel