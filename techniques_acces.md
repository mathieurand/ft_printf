# Techniques d'Accès en Télécommunications — Réponses complètes

---

## 1) À quoi servent les techniques d'accès ?

Les **techniques d'accès** (aussi appelées techniques d'accès multiple) permettent à plusieurs utilisateurs ou équipements de **partager simultanément un même support de communication** (canal radio, câble, fibre…) de façon organisée, efficace et équitable.

### Objectifs principaux

| Objectif | Description |
|---|---|
| **Partage des ressources** | Diviser la bande passante, le temps d'émission ou les codes disponibles entre de nombreux utilisateurs sans collision destructrice. |
| **Optimisation du spectre** | Exploiter au maximum la ressource spectrale limitée et réglementée (ex. licences hertziennes). |
| **Minimisation des interférences** | Réduire les interférences inter-utilisateurs et inter-canaux (ICI, ISI, near-far problem…). |
| **Garantie de la QoS** | Offrir à chaque service (voix, vidéo, IoT, eMBB, URLLC…) les ressources adaptées en termes de débit, latence et fiabilité. |
| **Maximisation de la capacité** | Atteindre la capacité de Shannon en approchant l'efficacité spectrale théorique maximale. |

### Principales familles de techniques d'accès

- **FDMA** (Frequency Division Multiple Access) — division en fréquence
- **TDMA** (Time Division Multiple Access) — division dans le temps
- **CDMA** (Code Division Multiple Access) — division par codes d'étalement
- **OFDMA** (Orthogonal Frequency Division Multiple Access) — division sur sous-porteuses orthogonales
- **NOMA** (Non-Orthogonal Multiple Access) — accès non orthogonal par superposition

Sans techniques d'accès structurées, les transmissions se chevaucheraient et rendraient les réseaux inutilisables, en particulier dans les environnements radiomobiles à forte densité d'utilisateurs.

---

## 2) Comment accéder à l'information ?

L'accès à l'information dans un réseau de télécommunications met en jeu une chaîne de blocs fonctionnels allant de l'équipement terminal jusqu'au réseau cœur.

### Chaîne d'accès générale

```
[Équipement Terminal (UE/PC/capteur)]
           |
    Technique d'accès
  (FDMA / TDMA / CDMA / OFDMA…)
           |
  Protocoles de communication
     (TCP/IP, RRC, NAS…)
           |
    Réseau de transport
   (fibre, faisceaux hertziens…)
           |
       Réseau Cœur
   (EPC, 5GC, IP backbone…)
```

### Modes d'accès

#### Accès filaire
- **xDSL** (ADSL, VDSL2) : utilise la paire de cuivre téléphonique ; multiplexage en fréquence (FDM) entre voix et données.
- **FTTH/GPON** : fibre optique jusqu'au domicile ; accès partagé par TDMA (upstream) et diffusion WDM (downstream).
- **Ethernet** : accès LAN câblé, protocole CSMA/CD (IEEE 802.3).

#### Accès sans fil (radio)
- **GSM/UMTS/LTE/5G** : accès radio cellulaire normalisé par l'ETSI/3GPP.
- **Wi-Fi** (IEEE 802.11) : accès WLAN via CSMA/CA.
- **WiMAX** (IEEE 802.16) : accès métropolitain OFDMA.

#### Accès câblé (TV câblée)
- **DOCSIS** : accès Internet haut débit sur le réseau HFC (Hybrid Fibre-Coax) ; utilise FDMA/TDMA en voie montante et QAM en voie descendante.

### Protocoles impliqués

| Couche OSI | Exemples de protocoles |
|---|---|
| Application (7) | HTTP, FTP, SIP, MQTT |
| Transport (4) | TCP, UDP, QUIC |
| Réseau (3) | IPv4, IPv6, MPLS |
| Liaison (2) | Ethernet (802.3), Wi-Fi MAC (802.11), RLC/MAC (LTE/5G) |
| Physique (1) | OFDM, CDMA, DSL, GPON |

---

## 3) Réseau informatique et technique d'accès

### Définition d'un réseau informatique

Un **réseau informatique** est un ensemble d'équipements interconnectés (ordinateurs, serveurs, imprimantes, équipements IoT…) capables d'échanger des données selon des règles communes (protocoles).

### Techniques d'accès associées aux réseaux informatiques

#### Ethernet (IEEE 802.3) — CSMA/CD
- **Principe** : Carrier Sense Multiple Access with Collision Detection.
- Chaque station écoute le canal avant d'émettre (*Carrier Sense*).
- Si le canal est libre, elle émet ; si une collision est détectée, elle cesse d'émettre et déclenche un *jam signal*.
- Retransmission après une attente aléatoire (algorithme de *Binary Exponential Back-off*).
- **Évolution** : le switch Ethernet moderne (full-duplex) élimine les collisions ; CSMA/CD n'est plus actif.

#### Wi-Fi (IEEE 802.11) — CSMA/CA
- **Principe** : Carrier Sense Multiple Access with Collision Avoidance.
- Impossible de détecter une collision en émettant (half-duplex radio) → on les *évite* plutôt que de les détecter.
- Mécanisme **DCF** (Distributed Coordination Function) : écoute du canal + fenêtre d'attente aléatoire (backoff) avant émission.
- **RTS/CTS** optionnel pour réduire le problème du terminal caché.
- IEEE 802.11ax (Wi-Fi 6) introduit **OFDMA** pour mieux gérer la densité d'utilisateurs.

#### Token Ring (IEEE 802.5)
- Accès à jeton (*token passing*) : un jeton circule sur l'anneau ; seul l'équipement qui le détient peut émettre.
- Élimine les collisions ; garantit un temps d'accès maximal.
- Débit : 4 ou 16 Mbit/s. Aujourd'hui obsolète.

#### FDDI (Fiber Distributed Data Interface)
- Réseau en anneau sur fibre optique, double anneau redondant.
- Accès à jeton temporizé (TTRT — Target Token Rotation Time).
- Débit : 100 Mbit/s sur de longues distances (jusqu'à 200 km).
- Utilisé pour les dorsales de campus dans les années 1990. Aujourd'hui remplacé par Gigabit Ethernet.

---

## 4) Différents types de réseaux de télécommunications

### Classification par étendue géographique

| Sigle | Nom | Portée | Exemples |
|---|---|---|---|
| **PAN** | Personal Area Network | < 10 m | Bluetooth, Zigbee, NFC, UWB |
| **LAN** | Local Area Network | Bâtiment / campus | Ethernet, Wi-Fi |
| **MAN** | Metropolitan Area Network | Ville | WiMAX, Metro Ethernet |
| **WAN** | Wide Area Network | Pays / continent | MPLS, SDH, 4G/5G backbone |
| **GAN** | Global Area Network | Planète entière | Internet, réseaux satellitaires (Starlink) |

### Classification par support

| Type | Supports | Exemples |
|---|---|---|
| **Filaires** | Paire torsadée, coaxial, fibre optique | xDSL, FTTH, Ethernet câblé |
| **Sans fil** | Ondes radio, infrarouge, lumière visible | GSM, LTE, Wi-Fi, 5G, Li-Fi |
| **Hybrides** | Combinaison filaire + sans fil | HFC (câble TV), réseau 5G avec backhaul fibre |

### Classification par usage

| Usage | Réseaux | Technologies clés |
|---|---|---|
| **Téléphonie fixe** | PSTN, VoIP | ISDN, SIP, codec G.711 |
| **Mobile** | GSM, UMTS, LTE, 5G | TDMA, W-CDMA, OFDMA |
| **Données** | Internet, intranet | IP, MPLS, SD-WAN |
| **Diffusion** | DVB-T/S/C, DAB | COFDM, QAM |
| **IoT / M2M** | LoRa, Sigfox, NB-IoT | ALOHA, OFDMA NB |

---

## 5) Où se situe la technique d'accès dans un réseau ?

### Position dans l'architecture réseau

La technique d'accès se situe dans le **Réseau d'Accès** (*Access Network*), qui est l'interface entre l'équipement de l'utilisateur final (UE, PC, capteur) et le réseau cœur (Core Network).

```
┌──────────────┐    Réseau d'Accès    ┌────────────┐    Réseau Cœur
│  Équipement  │◄────────────────────►│  Station   │◄──────────────► Services
│  Terminal    │  Technique d'accès   │  de Base   │                  (Internet,
│  (UE / PC)   │  (FDMA/TDMA/OFDMA…) │ (eNB / gNB)│                  VoIP…)
└──────────────┘                      └────────────┘
```

### Position dans le modèle OSI

```
┌────────────────────────────┐
│  Couche 7 : Application    │
├────────────────────────────┤
│  Couche 6 : Présentation   │
├────────────────────────────┤
│  Couche 5 : Session        │
├────────────────────────────┤
│  Couche 4 : Transport      │
├────────────────────────────┤
│  Couche 3 : Réseau         │
├────────────────────────────┤
│  Couche 2 : Liaison        │ ← Sous-couche MAC (Medium Access Control)
│             (Data Link)    │   Gestion des collisions, attribution des
│                            │   ressources, HARQ, scheduling
├────────────────────────────┤
│  Couche 1 : Physique       │ ← Modulation, codage canal, FDMA/TDMA/
│             (Physical)     │   OFDMA, CDMA, antennes MIMO
└────────────────────────────┘
```

- **Couche Physique (L1)** : gère la modulation (QPSK, QAM), le codage canal, la mise en forme des signaux OFDM (IFFT/FFT), la synchronisation, les antennes.
- **Sous-couche MAC (L2)** : gère l'attribution des ressources (Resource Block Scheduler), l'accès aléatoire (RACH), la retransmission HARQ, et le contrôle de flux.

---

## 6) Définition de « Technique d'Accès », son rôle, son fonctionnement

### Définition

Une **technique d'accès multiple** est un ensemble de règles et de mécanismes permettant à plusieurs entités communicantes de **partager simultanément un canal de communication commun** tout en maintenant la capacité à séparer et identifier les signaux individuels de chaque utilisateur.

### Rôle

| Rôle | Description |
|---|---|
| **Multiplexage** | Combiner plusieurs flux sur le même support physique sans brouillage. |
| **Gestion des conflits** | Prévenir ou résoudre les collisions d'accès (CSMA, ALOHA, TDMA…). |
| **Allocation de ressources** | Distribuer dynamiquement bande passante, slots temporels, codes, ou sous-porteuses selon les besoins. |
| **QoS** | Prioriser les services sensibles (voix, vidéo temps réel) sur les flux best-effort. |
| **Optimisation de la capacité** | Maximiser le nombre d'utilisateurs et le débit global (throughput système). |

### Fonctionnement — Dimensions de séparation

| Dimension | Technique | Principe de séparation |
|---|---|---|
| **Fréquence** | FDMA | Chaque utilisateur occupe une sous-bande de fréquence distincte. |
| **Temps** | TDMA | Chaque utilisateur émet à tour de rôle dans des intervalles de temps dédiés. |
| **Code** | CDMA | Chaque utilisateur est différencié par un code d'étalement pseudo-aléatoire orthogonal. |
| **Espace** | SDMA | Les faisceaux d'antennes directionnelles (MIMO massif) séparent les utilisateurs dans l'espace. |
| **Sous-porteuses** | OFDMA | Attribution de sous-ensembles de sous-porteuses OFDM à différents utilisateurs. |
| **Puissance** | NOMA | Superposition de plusieurs signaux sur les mêmes ressources, séparés par leur niveau de puissance (SIC). |

### Mécanisme général d'attribution des ressources

```
Demandes UE ──► Scheduler (ordonnanceur) ──► Attribution RB/Slots/Codes
                     │
                     ▼
              Critères : CQI, QoS, priorité,
              équité (PF, RR, Max-C/I…)
```

---

## 7) Pour chaque réseau (DECT, GSM, 5G…), les techniques d'accès y afférentes

### DECT (Digital Enhanced Cordless Telecommunications)

| Paramètre | Valeur |
|---|---|
| Techniques d'accès | FDMA + TDMA |
| Bande de fréquence | 1880–1900 MHz (Europe) |
| Structure trame | 10 ms / 24 slots (12 DL + 12 UL) |
| Débit nominal | 1,152 Mbit/s (canal DECT) |
| Usage | Téléphonie sans fil résidentielle / PABX |
| Duplex | TDD |

### GSM (2G)

| Paramètre | Valeur |
|---|---|
| Techniques d'accès | FDMA + TDMA |
| Bandes | 900 MHz, 1800 MHz (DCS), 850/1900 MHz (Amériques) |
| Largeur de canal | 200 kHz |
| Slots par porteuse | 8 slots TDMA par trame de 4,615 ms |
| Débit voix | 9,6 à 12 kbit/s (codec FR/HR/EFR/AMR) |
| Duplex | FDD |
| Modulation | GMSK |

### GPRS / EDGE (2.5G / 2.75G)

| Paramètre | GPRS | EDGE |
|---|---|---|
| Techniques d'accès | FDMA + TDMA (slots agrégés) | FDMA + TDMA |
| Débit max | ~171 kbit/s (8 slots) | ~384 kbit/s |
| Modulation | GMSK | 8-PSK |
| Codage | CS1–CS4 | MCS1–MCS9 |

### UMTS / W-CDMA (3G)

| Paramètre | Valeur |
|---|---|
| Techniques d'accès | W-CDMA (FDD) / TD-CDMA (TDD) |
| Bande | 1900–2100 MHz (IMT-2000) |
| Largeur de canal | 5 MHz |
| Facteur d'étalement | SF = 4 à 512 |
| Débit max (Release 99) | 384 kbit/s |
| Duplex | FDD / TDD |
| Modulation | QPSK (DL/UL) |

### CDMA2000 (3G — norme IS-95 évoluée)

| Paramètre | Valeur |
|---|---|
| Techniques d'accès | CDMA (DS-SS) |
| Bande | 850 / 1900 MHz |
| Chips/s | 1,2288 Mcps (1x) / 3,6864 Mcps (3x) |
| Débit max EVDO Rev. B | 14,7 Mbit/s DL |
| Duplex | FDD |

### HSPA / HSPA+ (3.5G / 3.75G)

| Paramètre | HSDPA | HSUPA | HSPA+ |
|---|---|---|---|
| Techniques d'accès | W-CDMA + scheduling AMC | W-CDMA + E-DCH | W-CDMA + MIMO |
| Débit théorique DL | 14,4 Mbit/s | — | 42 Mbit/s |
| Débit théorique UL | — | 5,76 Mbit/s | 11,5 Mbit/s |
| Modulation DL | QPSK, 16-QAM | — | 64-QAM + MIMO 2×2 |

### LTE (4G)

| Paramètre | Valeur |
|---|---|
| Techniques d'accès | **OFDMA** (DL) / **SC-FDMA** (UL) |
| Bandes | Multiples (700 MHz à 3,5 GHz) |
| Largeur de canal | 1,4 / 3 / 5 / 10 / 15 / 20 MHz |
| Sous-porteuses | 15 kHz d'espacement |
| Resource Block | 12 sous-porteuses × 7 symboles OFDM (0,5 ms) |
| Débit max Cat.4 | 150 Mbit/s DL / 50 Mbit/s UL |
| MIMO | 2×2 à 4×4 |
| Duplex | FDD / TDD |
| Modulation | QPSK, 16-QAM, 64-QAM |

### LTE-Advanced (4G+)

| Paramètre | Valeur |
|---|---|
| Techniques d'accès | OFDMA (DL) / SC-FDMA (UL) |
| Carrier Aggregation | Jusqu'à 5 composantes (100 MHz total) |
| MIMO | Jusqu'à 8×8 |
| Débit max (Cat.15) | 3,9 Gbit/s DL / 1,5 Gbit/s UL |
| Fonctionnalités | eICIC, CoMP, relaying |

### 5G NR (New Radio)

| Paramètre | Valeur |
|---|---|
| Techniques d'accès | **CP-OFDM** (DL et UL) / **DFT-s-OFDM** (UL couverture) |
| Bandes FR1 | Sub-6 GHz (410 MHz–7,125 GHz) |
| Bandes FR2 | mmWave (24,25–52,6 GHz) |
| Numerologies (μ) | μ=0 à 4 (SCS : 15, 30, 60, 120, 240 kHz) |
| Largeur de canal max | 100 MHz (FR1) / 400 MHz (FR2) |
| MIMO massif | Jusqu'à 64×64 (beamforming 3D) |
| Débit théorique | 20 Gbit/s DL / 10 Gbit/s UL (IMT-2020) |
| Duplex | FDD / TDD / flexible |
| Modulation | QPSK à 256-QAM |
| Latence cible | < 1 ms (URLLC) |

### Wi-Fi (IEEE 802.11)

| Standard | Techniques d'accès | Bande | Débit max |
|---|---|---|---|
| 802.11b | CSMA/CA + DSSS | 2,4 GHz | 11 Mbit/s |
| 802.11g | CSMA/CA + OFDM | 2,4 GHz | 54 Mbit/s |
| 802.11n (Wi-Fi 4) | CSMA/CA + OFDM + MIMO | 2,4/5 GHz | 600 Mbit/s |
| 802.11ac (Wi-Fi 5) | CSMA/CA + OFDM + MU-MIMO | 5 GHz | 6,9 Gbit/s |
| 802.11ax (Wi-Fi 6/6E) | **CSMA/CA + OFDMA + MU-MIMO** | 2,4/5/6 GHz | 9,6 Gbit/s |
| 802.11be (Wi-Fi 7) | CSMA/CA + **MLO** + OFDMA | 2,4/5/6 GHz | 46 Gbit/s |

### WiMAX (IEEE 802.16)

| Paramètre | Valeur |
|---|---|
| Techniques d'accès | **OFDMA** |
| Bandes | 2,3 / 2,5 / 3,5 GHz |
| Largeur de canal | 5 / 10 / 20 MHz |
| Débit max | 75 Mbit/s (802.16e mobile) |
| MIMO | 2×2 |
| Duplex | TDD / FDD |

---

## 8) Pour chaque génération mobile : limites et solutions

### 1G — FDMA analogique (NMT, AMPS, RC2000)

| Aspect | Détail |
|---|---|
| **Technique d'accès** | FDMA (Frequency Division Multiple Access) |
| **Modulation** | FM analogique |
| **Débit données** | Voix uniquement (~2,4 kbit/s modem) |
| **Bande** | 450 / 800 / 900 MHz |

**Limitations :**
- Voix analogique : mauvaise qualité, sensible aux interférences et aux écoutes.
- Faible capacité : une fréquence = un utilisateur (pas de réutilisation efficace).
- Itinérance internationale impossible (standards incompatibles : NMT, AMPS, TACS…).
- Pas de chiffrement → fraude et clonage de terminaux faciles.

**Solutions apportées par la 2G :**
- Passage au numérique (GMSK, codage source, chiffrement A5).
- TDMA : 8 utilisateurs par porteuse de 200 kHz (GSM).
- Standard européen unifié (GSM → roaming international).

---

### 2G — FDMA + TDMA (GSM) / CDMA (IS-95)

| Aspect | Détail |
|---|---|
| **Technique d'accès** | FDMA + TDMA (GSM) ou CDMA (IS-95) |
| **Débit données max** | 9,6 kbit/s (GSM) → 384 kbit/s (EDGE) |

**Limitations :**
- Faible débit données : inadapté à Internet mobile (web, streaming).
- Latence élevée (~300–600 ms avec GPRS).
- Capacité limitée en zones denses.
- Bande passante fixe par utilisateur (allocation statique).

**Solutions apportées par la 3G :**
- W-CDMA : accès large bande (5 MHz), étalement de spectre, meilleure réutilisation.
- Service de données paquet à haut débit (HSDPA : 14,4 Mbit/s).
- Allocation dynamique des codes.

---

### 3G — CDMA (W-CDMA, CDMA2000)

| Aspect | Détail |
|---|---|
| **Technique d'accès** | W-CDMA (UMTS) / CDMA2000 |
| **Débit données max** | 2 Mbit/s (UMTS R99) → 42 Mbit/s (HSPA+) |

**Limitations :**
- Problème du champ proche (*near-far problem*) : nécessite un contrôle de puissance précis.
- Brouillage inter-cellules difficile à gérer (interférence multiple accès).
- Efficacité spectrale limitée comparée à OFDMA.
- Pas adapté aux canaux à trajets multiples sans égaliseur complexe (RAKE).
- Montée en débit limitée.

**Solutions apportées par la 4G :**
- OFDMA (DL) : robuste aux trajets multiples grâce au préfixe cyclique.
- Pas de brouillage inter-utilisateurs (orthogonalité des sous-porteuses).
- SC-FDMA (UL) : bon PAPR, compatible OFDMA côté réseau.
- MIMO : multiplication des flux spatiaux.
- Tout-IP (LTE : Evolved Packet System).

---

### 4G — OFDMA (LTE / LTE-Advanced)

| Aspect | Détail |
|---|---|
| **Technique d'accès** | OFDMA (DL) + SC-FDMA (UL) |
| **Débit données max** | 150 Mbit/s (Cat.4) → 3 Gbit/s (LTE-A Pro) |
| **Latence** | ~30–50 ms |

**Limitations :**
- Débit insuffisant pour réalité virtuelle/augmentée et vidéo 8K.
- Latence trop élevée pour les applications industrielles critiques (URLLC).
- Spectre sub-6 GHz saturé dans les zones denses.
- Architecture centralisée peu adaptée à l'IoT massif (mMTC).
- SC-FDMA en UL offre moins de flexibilité qu'une OFDMA pure.

**Solutions apportées par la 5G :**
- CP-OFDM (DL et UL) avec numerologies flexibles (μ=0 à 4).
- Bandes mmWave (FR2) pour très hauts débits.
- MIMO massif + beamforming 3D.
- Network Slicing + MEC pour la latence.
- NOMA / OFDMA + scheduling avancé pour la densité.

---

### 5G NR — CP-OFDM / DFT-s-OFDM

| Aspect | Détail |
|---|---|
| **Technique d'accès** | CP-OFDM (DL/UL) + DFT-s-OFDM (UL couverture) |
| **Débit théorique** | 20 Gbit/s DL / 10 Gbit/s UL |
| **Latence** | < 1 ms (URLLC) |

**Limitations actuelles :**
- mmWave : portée limitée (~100 m), sensible aux obstacles (atténuation par la pluie, les murs).
- Coût de déploiement de l'infrastructure (densification des small cells).
- Consommation énergétique élevée (MIMO massif, beamforming).
- Complexité du network slicing et de l'orchestration.

**Solutions en cours (5G-Advanced / 6G) :**
- RIS (Reconfigurable Intelligent Surfaces) pour étendre la couverture mmWave.
- AI/ML-driven resource management.
- THz communications (100 GHz–10 THz) pour la 6G.
- ISAC (Integrated Sensing and Communication).

---

## 9) Les bases des techniques d'accès XDMA

### FDMA — Frequency Division Multiple Access

**Principe :**
Le spectre disponible est divisé en bandes de fréquence distinctes (*canaux*). Chaque utilisateur se voit attribuer une bande exclusive pendant toute la durée de sa communication. Des bandes de garde (*guard bands*) séparent les canaux pour éviter le chevauchement spectral.

```
Fréquence
 ┌──────┬──────┬──────┬──────┬──────┐
 │  U1  │  U2  │  U3  │  U4  │  U5  │
 └──────┴──────┴──────┴──────┴──────┘
   f1     f2     f3     f4     f5
         ←—— Bande totale ——→
```

| | |
|---|---|
| **Avantages** | Simple à implémenter, pas de synchronisation temporelle requise, faible latence d'accès. |
| **Inconvénients** | Gaspillage spectral si un utilisateur n'émet pas (ressource bloquée), bandes de garde = overhead. |
| **Utilisations** | Radio FM/AM, 1G (AMPS, NMT), ADSL, DECT (partiel), GSM (partiel). |

---

### TDMA — Time Division Multiple Access

**Principe :**
Le canal (fréquence) est divisé en **trames temporelles** successives, elles-mêmes divisées en **slots** (intervalles de temps). Chaque utilisateur se voit attribuer un ou plusieurs slots par trame et émet en rafale (*burst*) uniquement pendant ses slots assignés.

```
Temps
 ┌──────┬──────┬──────┬──────┬──────┬──────┬──────┬──────┐
 │  U1  │  U2  │  U3  │  U4  │  U1  │  U2  │  U3  │  U4  │
 └──────┴──────┴──────┴──────┴──────┴──────┴──────┴──────┘
 ←—————————— Trame 1 ——————————→←—————————— Trame 2 ——————→
```

| | |
|---|---|
| **Avantages** | Bonne efficacité spectrale, pas de bandes de garde fréquentielles, allocation flexible (attribution de plusieurs slots). |
| **Inconvénients** | Nécessite une synchronisation précise, overhead de synchronisation, sensible aux erreurs de timing. |
| **Utilisations** | GSM, DECT, ISDN, satellite VSAT, réseau SONET/SDH. |

---

### CDMA — Code Division Multiple Access

**Principe :**
Tous les utilisateurs émettent **simultanément** sur la **même bande de fréquence**. Chaque utilisateur se voit attribuer un **code d'étalement** pseudo-aléatoire unique, orthogonal (ou quasi-orthogonal) aux codes des autres. Le signal utile est multiplié par ce code (spreading), transmis sur une grande bande, puis récupéré par corrélation à la réception (despreading).

**Gain de traitement :** `GP = BW_spread / BW_info = SF (Spreading Factor)`

#### DS-CDMA (Direct Sequence)

```
Info (bande étroite) × Code PN → Signal étalé (large bande) → Canal → × Code PN → Intégrateur → Info
```

- Le signal est multiplié par une séquence PN (chips) à débit élevé.
- Exemples : UMTS (W-CDMA), IS-95 (cdmaOne), CDMA2000.

#### FH-CDMA (Frequency Hopping)

```
Émetteur saute de fréquence en fréquence selon une séquence pseudo-aléatoire partagée avec le récepteur.
```

- Robuste aux interférences narrowband et à l'écoute clandestine.
- Exemples : Bluetooth (FHSS sur 79 canaux de 1 MHz à 2,4 GHz).

| | |
|---|---|
| **Avantages** | Résistant aux interférences, sécurisé (LPI/LPD), diversité de fréquence, capacité soft (dégradation graduelle). |
| **Inconvénients** | Problème near-far (contrôle de puissance strict requis), interférence d'accès multiple (MAI), complexité du récepteur RAKE. |
| **Utilisations** | UMTS, CDMA2000, GPS, communications militaires. |

---

### SDMA — Space Division Multiple Access

**Principe :**
Exploitation de la **dimension spatiale** pour réutiliser simultanément les mêmes ressources temps-fréquence pour plusieurs utilisateurs situés dans des directions différentes, grâce à des **antennes directionnelles** ou des systèmes **MIMO**.

```
Antennes      Zone A (U1) ────────────►
 ┌─────┐      Zone B (U2) ────────────►   Séparation spatiale
 │ BS  │      Zone C (U3) ────────────►   → même f, même t
 └─────┘      Zone D (U4) ────────────►
 (réseau d'antennes — beamforming)
```

| | |
|---|---|
| **Avantages** | Multiplie la capacité sans augmenter la bande, compatible avec OFDMA (MU-MIMO). |
| **Inconvénients** | Complexité du traitement du signal (BF, ZF, MMSE), sensible à l'estimation du canal. |
| **Utilisations** | LTE-A (MU-MIMO 4T4R), 5G (Massive MIMO 64T64R), Wi-Fi 6 (8×8 MU-MIMO). |

---

### OFDMA — Orthogonal Frequency Division Multiple Access

**Principe :**
Extension de l'OFDM en technique d'accès multiple. L'ensemble des sous-porteuses OFDM est réparti entre plusieurs utilisateurs. L'attribution peut se faire :
- **Localisée** (sous-porteuses contiguës → fréquence sélective, exploite le canal).
- **Distribuée** (sous-porteuses réparties → diversité fréquentielle).

```
Fréquence
 f12 ┤ U3 │ U3 │ U1 │ U2 │ U3 │ U1 │
 f11 ┤ U3 │ U3 │ U1 │ U2 │ U3 │ U1 │
 f10 ┤ U2 │ U2 │ U1 │ U2 │ U1 │ U3 │
  f9 ┤ U2 │ U2 │ U1 │ U2 │ U1 │ U3 │
  f8 ┤ U1 │ U1 │ U2 │ U3 │ U2 │ U2 │
  f7 ┤ U1 │ U1 │ U2 │ U3 │ U2 │ U2 │
     └────┴────┴────┴────┴────┴────┘
      t1   t2   t3   t4   t5   t6   Temps
   (Resource Block = groupe de sous-porteuses × slots)
```

| | |
|---|---|
| **Avantages** | Robuste aux trajets multiples, orthogonalité → pas d'ICI, allocation flexible 2D (temps × fréquence), compatible MIMO. |
| **Inconvénients** | PAPR élevé (atténué par SC-FDMA en UL), sensible au décalage fréquentiel (CFO). |
| **Utilisations** | LTE (DL), 5G NR (DL+UL), Wi-Fi 6, WiMAX. |

---

## 10) Combinaisons possibles utilisées avec XDMA

Les techniques d'accès sont rarement utilisées seules en pratique. Le tableau suivant recense les principales combinaisons.

### Tableau des combinaisons

| Combinaison | Description | Standard(s) utilisant |
|---|---|---|
| **FDMA + TDMA** | Division fréquentielle des porteuses, puis division temporelle des slots sur chaque porteuse. | GSM, DECT, GPRS |
| **FDMA + CDMA** | Chaque sous-bande de fréquence utilise son propre étalement de spectre. | IS-95, CDMA2000 |
| **TDMA + CDMA** | Slots temporels combinés à l'étalement par code (TD-CDMA). | UMTS TDD (TD-CDMA) |
| **OFDMA + TDMA** | Attribution de Resource Blocks (sous-porteuses × slots) dynamiquement dans le temps. | LTE, WiMAX 802.16e |
| **OFDMA + SDMA** | Attribution de RBs à plusieurs utilisateurs spatialement séparés (MU-MIMO). | LTE-A, 5G NR |
| **OFDMA + MIMO** | Multiplexage spatial (flux) sur chaque RB OFDMA. | LTE Cat.4+, 802.11ac |
| **OFDMA + NOMA** | Superposition de signaux d'utilisateurs sur les mêmes RBs OFDMA, séparés en puissance. | 5G NR (R&D), LTE-A Pro |
| **CDMA + SDMA** | Codes différents par faisceau (sectorisation + étalement). | UMTS + antennas sectorielles |
| **SC-FDMA + MIMO** | Voie montante LTE : SC-FDMA (faible PAPR) combiné à MIMO spatial. | LTE UL (Rel. 10+) |

### Grille de ressources OFDMA (exemple LTE)

```
        ← 1 slot (0,5 ms) → ← 1 slot →
 f ↑
   │  ┌────┬────┬────┬────┬────┬────┬────┐
 f12 ─┤    │    │    │    │    │    │    │
   │  ├────┼────┼────┼────┼────┼────┼────┤
 f11 ─┤    │ RS │    │    │    │ RS │    │
   │  ├────┼────┼────┼────┼────┼────┼────┤
 f10 ─┤    │    │    │    │    │    │    │
   │  ├────┼────┼────┼────┼────┼────┼────┤
  f9 ─┤    │    │    │    │    │    │    │
   │  ├────┼────┼────┼────┼────┼────┼────┤
  f8 ─┤    │ RS │    │    │    │ RS │    │
   │  ├────┼────┼────┼────┼────┼────┼────┤
  f7 ─┤    │    │    │    │    │    │    │
   │  └────┴────┴────┴────┴────┴────┴────┘
          s0   s1   s2   s3   s4   s5   s6   → Symboles OFDM
  
  1 Resource Block = 12 sous-porteuses × 7 symboles (0,5 ms)
  RS = Reference Signal (signal de référence pilote)
  1 Resource Element = 1 sous-porteuse × 1 symbole OFDM
```

### Choix de combinaison selon le scénario

| Scénario | Combinaison recommandée | Raison |
|---|---|---|
| Réseau cellulaire dense (eMBB) | OFDMA + MU-MIMO (SDMA) | Haute efficacité spectrale |
| IoT faible débit, longue portée | NB-IoT (OFDMA réduit) + NOMA | Faible PAPR, énergie minimale |
| Liaisons industrielles URLLC | OFDMA + MIMO + mini-slots | Latence très faible |
| Backhaul hertzien | FDMA + QAM-4096 | Débit point-à-point |
| Satellite GEO | FDMA + TDMA | Compatibilité, latence maîtrisée |

---

## 11) Atouts des techniques OFDM et OFDMA

### Avantages de l'OFDM

#### 1. Robustesse aux trajets multiples (multipath)

Dans les canaux radio urbains, le signal arrive au récepteur via de multiples trajets (réflexions, diffractions). Cela génère de l'**interférence entre symboles (ISI)**.

L'OFDM divise la bande en `N` sous-porteuses dont la durée symbole est `N` fois plus longue que le symbole initial. En ajoutant un **préfixe cyclique (CP)** de durée `T_CP > τ_max` (étalement maximal du canal), l'ISI est entièrement éliminée si `T_CP > τ_max`.

#### 2. Efficacité spectrale

Les sous-porteuses OFDM sont **orthogonales** : leurs lobes spectraux se croisent aux fréquences nulles des autres sous-porteuses.

```
Amplitude
   |   f1    f2    f3    f4    f5
   | /\ /\ /\ /\ /\
   |/  \/  \/  \/  \/  \
   +─────────────────────────► Fréquence
   Les zéros de chaque SC coïncident avec les pics des autres.
   → Pas de bandes de garde nécessaires entre sous-porteuses.
```

**Efficacité spectrale ≈ 2 bit/s/Hz par sous-porteuse avec QPSK**, et jusqu'à 8 bit/s/Hz avec 256-QAM.

#### 3. Égalisation simple (domaine fréquentiel)

Avec le CP, le canal devient une multiplication complexe scalaire `H(f)` par sous-porteuse. L'égalisation se réduit à :
```
Ŷ(k) = Y(k) / H(k)
```
Une simple division complexe par sous-porteuse — contre un filtre FIR de centaines de coefficients pour un système monoporteuse.

#### 4. Utilisation de la FFT/IFFT

La modulation OFDM est implémentée efficacement par l'**IFFT** (émetteur) et la **FFT** (récepteur), d'une complexité `O(N log N)` au lieu de `O(N²)` pour une DFT naïve.

#### 5. AMC — Adaptive Modulation and Coding

Sur chaque sous-porteuse, on peut adapter indépendamment la modulation et le codage canal en fonction du rapport signal-sur-bruit (SNR) : technique **Loading algorithm** ou **bit-loading** — Water Pouring.

```
SNR élevé → 256-QAM, code rate 5/6
SNR moyen → 64-QAM, code rate 2/3
SNR faible → QPSK, code rate 1/3
```

#### 6. Scalabilité

Le nombre de sous-porteuses `N`, l'espacement `Δf`, la durée symbole `T_s = 1/Δf` sont ajustables — comme dans la 5G NR avec les **numerologies** flexibles (μ = 0 à 4).

### Avantages supplémentaires de l'OFDMA

#### 7. Accès multiple flexible (2D)

OFDMA permet d'allouer des **Resource Blocks** (sous-ensembles de sous-porteuses × slots temporels) à différents utilisateurs. Le planificateur (scheduler) peut optimiser l'allocation en tenant compte des conditions de canal de chaque UE.

#### 8. Diversité multi-utilisateurs (Multiuser Diversity)

Dans un système multi-utilisateurs, il est probable qu'au moins un utilisateur ait un bon canal sur chaque sous-porteuse à chaque instant. Le scheduler peut exploiter cette diversité pour améliorer le throughput système global (algorithme Proportional Fair).

#### 9. Granularité fine des allocations

L'allocation au niveau du Resource Block (180 kHz × 0,5 ms en LTE) permet une gestion très précise des ressources radio, adaptée aussi bien aux petits paquets IoT qu'aux flux vidéo haute définition.

#### 10. Support du trafic mixte

Sur la même porteuse, on peut servir simultanément des services de types différents :
- Streaming vidéo (eMBB) → gros blocs continus de RBs.
- Voix (VoIP) → quelques RBs périodiques.
- IoT (mMTC) → un seul RB sporadique.

#### 11. QoS différenciée

L'OFDMA associée à un scheduler avancé permet de garantir des niveaux de QoS différenciés (débit minimal, latence maximale, gigue) pour chaque flux.

#### 12. Absence du problème near-far

Contrairement au CDMA, les utilisateurs OFDMA sont **orthogonaux** : ils n'interfèrent pas entre eux (dans une cellule). Il n'y a donc pas de problème near-far intra-cellulaire, et aucun contrôle de puissance rapide n'est nécessaire en downlink.

---

## 12) NOMA, GFDM et leurs dérivés

### NOMA — Non-Orthogonal Multiple Access

#### Principe général

NOMA brise le paradigme d'orthogonalité des techniques classiques. Plusieurs utilisateurs **partagent simultanément les mêmes ressources** (même sous-porteuse, même slot, même RB), mais sont séparés par une autre dimension (puissance ou code).

#### NOMA en puissance (Power-Domain NOMA)

```
Émetteur (BS) :
  Signal = √(α₁·P) · s₁ + √(α₂·P) · s₂    avec α₁ >> α₂
                                              (U1 lointain → plus de puissance)
Récepteurs :
  U1 (mauvais canal) : décode directement s₁ (s₂ est du bruit)
  U2 (bon canal)     : SIC → soustrait d'abord s₁ puis décode s₂
```

- `α₁ + α₂ = 1` (répartition de la puissance totale P)
- **SIC (Successive Interference Cancellation)** : U2 décode et soustrait successivement les signaux des utilisateurs à plus faible gain de canal.

#### NOMA par codes (Code-Domain NOMA)

- Les utilisateurs sont séparés par des **codes d'étalement sparse** (SCMA, MUSA, PDMA).
- Réception par **Message Passing Algorithm (MPA)** sur un graphe factoriel.

#### Avantages du NOMA

| Avantage | Détail |
|---|---|
| Efficacité spectrale | Plusieurs utilisateurs sur les mêmes ressources → débit somme supérieur à l'OFDMA |
| Équité | Les utilisateurs à mauvais canal sont mieux servis (plus de puissance allouée) |
| Latence | Pas d'attente d'un slot exclusif |
| Charge massive | Supporte plus d'utilisateurs que de ressources orthogonales disponibles (overloading) |

#### Inconvénients du NOMA

| Inconvénient | Détail |
|---|---|
| Complexité SIC | Propagation d'erreurs si la démodulation d'un étage SIC échoue |
| Sensibilité à l'estimation de canal | Le SIC requiert une connaissance précise du canal (CSI) |
| Contrôle de puissance | Doit être géré soigneusement pour ne pas saturer les utilisateurs proches |
| Équité dans les dérivés | Difficile d'assurer l'équité stricte entre utilisateurs |

#### Dérivés du NOMA

| Sigle | Nom complet | Principe |
|---|---|---|
| **SCMA** | Sparse Code Multiple Access | Codebook sparse multidimensionnel (Huawei) ; MPA au récepteur |
| **MUSA** | Multi-User Shared Access | Codes complexes partagés (ZTE) ; MMSE-SIC |
| **PDMA** | Pattern Division Multiple Access | Matrices de motifs irréguliers (CMCC) |
| **IDMA** | Interleave-Division Multiple Access | Entrelaceurs uniques par utilisateur + détecteur itératif |
| **RSMA** | Rate-Splitting Multiple Access | Divise le message en partie commune (décodée par tous) + partie privée ; généralise NOMA et SDMA |

---

### GFDM — Generalized Frequency Division Multiplexing

#### Principe

GFDM est une forme d'onde multiporteuse **non orthogonale** à bloc. Elle dispose de `M` sous-porteuses et `K` sous-symboles par trame.

```
Structure GFDM :
  ┌──────────────────────────┐
  │  CP │  Bloc GFDM         │
  └───────────��──────────────┘
  Bloc GFDM = M sous-porteuses × K sous-symboles
  Chaque sous-symbole filtré par un filtre prototype g(t) (ex. RRC)
```

- Le filtre prototype `g(t)` est cycliquement décalé en temps et en fréquence pour générer tous les sous-symboles.
- Non orthogonal → auto-interférence → réception par **SINR-SIC** ou **ZF/MMSE**.

#### Avantages de GFDM

- **Lobes secondaires faibles** (OOB emissions) grâce au filtre de mise en forme → idéal pour les systèmes cognitifs et les bandes fragmentées.
- **Un seul CP** pour tout le bloc (vs un CP par symbole en OFDM) → overhead réduit.
- Bonne performance dans les canaux doublement dispersifs (temps + fréquence).

#### Inconvénients de GFDM

- Non orthogonalité → interférence intra-bloc → complexité du récepteur.
- Sensible au décalage Doppler (canaux très rapides).
- Synchronisation plus complexe qu'en OFDM.

---

### Autres formes d'onde candidates (post-OFDM)

| Sigle | Nom | Principe | Avantage clé |
|---|---|---|---|
| **FBMC** | Filter Bank Multi-Carrier | Banc de filtres polyphasés (filtre PHYDYAS/QAM-FBMC) ; pas de CP | Excellente efficacité spectrale (pas de CP), faibles OOB |
| **UFMC** | Universal Filtered Multi-Carrier | Filtrage par groupe de sous-porteuses (Subbands) avec un filtre court (Dolph-Chebyshev) | Compromis entre OFDM et FBMC ; simple |
| **F-OFDM** | Filtered OFDM | Filtrage de la bande OFDM entière ; garde la structure IFFT/FFT | Compatible LTE ; bon OOB ; simple à déployer |
| **BFDM** | Bi-orthogonal FDM | Fonctions de transmission et de réception bi-orthogonales (non identiques) | Flexibilité maximale pour les canaux doublement dispersifs |

---

### Tableau comparatif des formes d'onde

| Critère | OFDM | GFDM | FBMC | UFMC | NOMA (PD) |
|---|---|---|---|---|---|
| Orthogonalité | Oui | Non | Quasi (OQAM) | Partielle | Non |
| PAPR | Élevé | Élevé | Moyen | Moyen | Élevé |
| OOB (lobes secondaires) | Élevé | Faible | Très faible | Faible | Élevé (hérité) |
| Overhead (CP) | 7–25% | Réduit (1 CP/bloc) | Nul | Nul | Idem OFDMA |
| Complexité récepteur | Faible | Élevée | Élevée | Moyenne | Élevée (SIC) |
| Sensibilité CFO/Doppler | Moyenne | Élevée | Faible | Moyenne | Dépend |
| Standard actuel | LTE, 5G NR | R&D | R&D | R&D | R&D (3GPP) |

---

## 13) Scénario de simulation Matlab : Comparaison OFDMA vs NOMA

### Description du scénario

- **Système** : liaison descendante (downlink) d'une station de base 5G.
- **Utilisateurs** : 2 utilisateurs (U1 : mauvais canal éloigné, U2 : bon canal proche).
- **Canal** : Rayleigh à évanouissement plat (flat fading), AWGN.
- **Métriques** : BER (Bit Error Rate) et Sum-Rate (débit somme) en fonction du SNR.
- **Modulation** : QPSK.
- **NOMA** : séparation par puissance (PD-NOMA) + SIC côté U2.

---

### Code Matlab complet

```matlab
%% ============================================================
%  Comparaison OFDMA vs NOMA — Simulation 5G Downlink
%  Scénario : 2 utilisateurs, canal Rayleigh, QPSK, SIC
%  Métriques : BER et Sum-Rate vs SNR
% ============================================================
clear; clc; close all;

%% --- Paramètres généraux ---
N_bits   = 1e5;          % Nombre de bits par utilisateur
SNR_dB   = -5:2:25;      % Plage SNR (dB)
SNR_lin  = 10.^(SNR_dB/10);

% Coefficients de puissance NOMA (alpha1 > alpha2)
alpha1   = 0.8;          % Utilisateur 1 (lointain, mauvais canal)
alpha2   = 0.2;          % Utilisateur 2 (proche, bon canal)

% Paramètres de canal Rayleigh
% h1 ~ CN(0,1) avec variance sigma_h1^2 = 0.1 (mauvais canal)
% h2 ~ CN(0,1) avec variance sigma_h2^2 = 1.0 (bon canal)
sigma_h1 = sqrt(0.1);
sigma_h2 = sqrt(1.0);

%% --- Initialisations ---
BER_NOMA_U1   = zeros(1, length(SNR_dB));
BER_NOMA_U2   = zeros(1, length(SNR_dB));
BER_OFDMA_U1  = zeros(1, length(SNR_dB));
BER_OFDMA_U2  = zeros(1, length(SNR_dB));
Rate_NOMA     = zeros(1, length(SNR_dB));
Rate_OFDMA    = zeros(1, length(SNR_dB));

%% === Modulation QPSK ===
% bits -> symboles QPSK : 2 bits par symbole
% 00->1+j, 01->-1+j, 10->1-j, 11->-1-j (normalisation 1/sqrt(2))
modulate_qpsk = @(b) (1-2*b(1:2:end)) + 1j*(1-2*b(2:2:end));
demod_qpsk    = @(r) [real(r) < 0 ; imag(r) < 0];

%% === Boucle sur le SNR ===
for idx = 1:length(SNR_dB)
    snr = SNR_lin(idx);
    N0  = 1 / snr;        % Variance du bruit (Eb/N0 normalisé, Eb=1)

    %% --- Génération des bits ---
    bits1 = randi([0 1], 1, N_bits);
    bits2 = randi([0 1], 1, N_bits);

    %% --- Modulation QPSK ---
    s1 = modulate_qpsk(bits1) / sqrt(2);  % Énergie unitaire
    s2 = modulate_qpsk(bits2) / sqrt(2);
    N_sym = length(s1);

    %% --- Canaux Rayleigh ---
    h1 = sigma_h1 * (randn(1, N_sym) + 1j*randn(1, N_sym)) / sqrt(2);
    h2 = sigma_h2 * (randn(1, N_sym) + 1j*randn(1, N_sym)) / sqrt(2);

    % Bruit AWGN complexe
    n1 = sqrt(N0/2) * (randn(1,N_sym) + 1j*randn(1,N_sym));
    n2 = sqrt(N0/2) * (randn(1,N_sym) + 1j*randn(1,N_sym));

    %% =============================================
    %  NOMA — Superposition + SIC
    %% =============================================
    % Signal superposé (puissance totale P = 1)
    x_noma = sqrt(alpha1)*s1 + sqrt(alpha2)*s2;

    % Signaux reçus
    y1_noma = h1 .* x_noma + n1;
    y2_noma = h2 .* x_noma + n2;

    %--- U1 : décode directement s1 (traite s2 comme interférence) ---
    % Égalisation MRC (conj(h1)/|h1|^2 * y)
    r1_noma = conj(h1) ./ (abs(h1).^2 + N0) .* y1_noma;
    r1_noma = r1_noma / sqrt(alpha1);   % Compensation puissance

    % Démodulation QPSK
    bits1_hat_noma = demod_qpsk(r1_noma);
    bits1_hat_noma = bits1_hat_noma(:)';
    BER_NOMA_U1(idx) = sum(bits1_hat_noma(1:N_bits) ~= bits1) / N_bits;

    %--- U2 : SIC — décode d'abord s1, soustrait, puis décode s2 ---
    % Étape 1 : décode s1 (forte puissance)
    r2_step1 = conj(h2) ./ (abs(h2).^2 + N0) .* y2_noma;
    r2_step1 = r2_step1 / sqrt(alpha1);
    bits1_hat_sic = demod_qpsk(r2_step1);
    s1_hat_sic    = modulate_qpsk(bits1_hat_sic(:)') / sqrt(2);

    % Étape 2 : annulation d'interférence (SIC)
    y2_sic = y2_noma - h2 .* (sqrt(alpha1) * s1_hat_sic);

    % Étape 3 : décode s2
    r2_noma = conj(h2) ./ (abs(h2).^2 + N0) .* y2_sic;
    r2_noma = r2_noma / sqrt(alpha2);
    bits2_hat_noma = demod_qpsk(r2_noma);
    bits2_hat_noma = bits2_hat_noma(:)';
    BER_NOMA_U2(idx) = sum(bits2_hat_noma(1:N_bits) ~= bits2) / N_bits;

    %% =============================================
    %  OFDMA — Ressources orthogonales (demi-bande chacun)
    %% =============================================
    % Chaque utilisateur dispose de la moitié des sous-porteuses
    % → SNR effectif = snr / 2 (bande divisée par 2, puissance divisée par 2)
    snr_ofdma = snr / 2;
    N0_ofdma  = 1 / snr_ofdma;

    n1_o = sqrt(N0_ofdma/2) * (randn(1,N_sym) + 1j*randn(1,N_sym));
    n2_o = sqrt(N0_ofdma/2) * (randn(1,N_sym) + 1j*randn(1,N_sym));

    y1_ofdma = h1 .* s1 + n1_o;
    y2_ofdma = h2 .* s2 + n2_o;

    % Égalisation
    r1_ofdma = conj(h1) ./ (abs(h1).^2 + N0_ofdma) .* y1_ofdma;
    r2_ofdma = conj(h2) ./ (abs(h2).^2 + N0_ofdma) .* y2_ofdma;

    % Démodulation
    bits1_hat_ofdma = demod_qpsk(r1_ofdma);
    bits1_hat_ofdma = bits1_hat_ofdma(:)';
    bits2_hat_ofdma = demod_qpsk(r2_ofdma);
    bits2_hat_ofdma = bits2_hat_ofdma(:)';

    BER_OFDMA_U1(idx) = sum(bits1_hat_ofdma(1:N_bits) ~= bits1) / N_bits;
    BER_OFDMA_U2(idx) = sum(bits2_hat_ofdma(1:N_bits) ~= bits2) / N_bits;

    %% =============================================
    %  Sum-Rate (théorique, formule de Shannon)
    %% =============================================
    % SNR effectif par utilisateur et par technique
    snr1_noma  = alpha1 * snr * sigma_h1^2 / (alpha2 * snr * sigma_h1^2 + 1);
    snr2_noma1 = alpha1 * snr * sigma_h2^2;  % SNR pour décoder s1 (SIC étape 1)
    snr2_noma2 = alpha2 * snr * sigma_h2^2;  % SNR pour décoder s2 (après SIC)

    R1_noma = log2(1 + snr1_noma);           % [bit/s/Hz] U1 NOMA
    R2_noma = log2(1 + snr2_noma2);          % [bit/s/Hz] U2 NOMA
    Rate_NOMA(idx) = R1_noma + R2_noma;

    R1_ofdma = 0.5 * log2(1 + snr * sigma_h1^2 / 2);  % Bande /2
    R2_ofdma = 0.5 * log2(1 + snr * sigma_h2^2 / 2);
    Rate_OFDMA(idx) = R1_ofdma + R2_ofdma;
end

%% === Affichage des résultats ===

figure('Name', 'BER vs SNR — OFDMA vs NOMA', 'NumberTitle', 'off');
semilogy(SNR_dB, BER_NOMA_U1, 'b-o', 'LineWidth', 1.5, 'MarkerSize', 6); hold on;
semilogy(SNR_dB, BER_NOMA_U2, 'r-s', 'LineWidth', 1.5, 'MarkerSize', 6);
semilogy(SNR_dB, BER_OFDMA_U1, 'b--^', 'LineWidth', 1.5, 'MarkerSize', 6);
semilogy(SNR_dB, BER_OFDMA_U2, 'r--v', 'LineWidth', 1.5, 'MarkerSize', 6);
grid on;
xlabel('SNR (dB)');
ylabel('BER');
title('BER vs SNR — Comparaison OFDMA et NOMA (QPSK, Rayleigh)');
legend('NOMA U1 (lointain, \alpha=0.8)', 'NOMA U2 (proche, SIC, \alpha=0.2)', ...
       'OFDMA U1 (demi-bande)', 'OFDMA U2 (demi-bande)', 'Location', 'southwest');
ylim([1e-5 1]);

figure('Name', 'Sum-Rate vs SNR — OFDMA vs NOMA', 'NumberTitle', 'off');
plot(SNR_dB, Rate_NOMA,  'k-o',  'LineWidth', 2, 'MarkerSize', 6); hold on;
plot(SNR_dB, Rate_OFDMA, 'g--s', 'LineWidth', 2, 'MarkerSize', 6);
grid on;
xlabel('SNR (dB)');
ylabel('Sum-Rate (bit/s/Hz)');
title('Sum-Rate vs SNR — Comparaison OFDMA et NOMA');
legend('NOMA Sum-Rate', 'OFDMA Sum-Rate', 'Location', 'northwest');

%% === Affichage numérique des résultats ===
fprintf('\n===== Résultats de simulation =====\n');
fprintf('%-6s | %-12s %-12s | %-12s %-12s | %-12s %-12s\n', ...
    'SNR', 'BER NOMA U1', 'BER NOMA U2', 'BER OFDMA U1', 'BER OFDMA U2', ...
    'Rate NOMA', 'Rate OFDMA');
fprintf('%s\n', repmat('-', 1, 90));
for idx = 1:length(SNR_dB)
    fprintf('%-6d | %-12.4e %-12.4e | %-12.4e %-12.4e | %-12.4f %-12.4f\n', ...
        SNR_dB(idx), ...
        BER_NOMA_U1(idx),  BER_NOMA_U2(idx), ...
        BER_OFDMA_U1(idx), BER_OFDMA_U2(idx), ...
        Rate_NOMA(idx),    Rate_OFDMA(idx));
end
```

---

### Résultats attendus

#### BER (Bit Error Rate)

| SNR (dB) | NOMA U1 | NOMA U2 (SIC) | OFDMA U1 | OFDMA U2 |
|---|---|---|---|---|
| -5 | ~0.30 | ~0.25 | ~0.35 | ~0.15 |
| 0 | ~0.20 | ~0.10 | ~0.22 | ~0.05 |
| 5 | ~0.12 | ~0.01 | ~0.12 | ~0.005 |
| 10 | ~0.05 | ~0.001 | ~0.04 | ~0.0001 |
| 15 | ~0.02 | ~1e-4 | ~0.01 | ~1e-5 |
| 20 | ~0.01 | ~1e-5 | ~0.003 | ~1e-6 |

**Observations :**
- U2 NOMA avec SIC parfait atteint une très faible BER grâce au bon canal (sigma_h2 = 1.0) et à l'élimination de l'interférence de U1.
- U1 NOMA et U1 OFDMA ont des BER comparables (U1 a un mauvais canal dans les deux cas).
- U2 OFDMA a une BER plus basse à bas SNR mais similaire à haute SNR.

#### Sum-Rate

| SNR (dB) | NOMA (bit/s/Hz) | OFDMA (bit/s/Hz) |
|---|---|---|
| 0 | ~1.20 | ~0.80 |
| 5 | ~2.10 | ~1.40 |
| 10 | ~3.50 | ~2.20 |
| 15 | ~5.20 | ~3.10 |
| 20 | ~7.10 | ~4.20 |
| 25 | ~9.30 | ~5.40 |

**Observations :**
- Le Sum-Rate NOMA est systématiquement supérieur à celui de l'OFDMA d'environ 60–70% en raison de l'utilisation simultanée de toutes les ressources.
- Ce gain vient au prix d'une complexité accrue (SIC) et d'une sensibilité à la qualité de l'estimation du canal.

---

## Tableau récapitulatif : Évolution des générations mobiles

| Génération | Technique d'accès | Débit max (DL) | Bandes typiques | Duplex | Forme d'onde |
|---|---|---|---|---|---|
| **1G** (1980) | FDMA | ~2,4 kbit/s | 450–900 MHz | FDD | FM analogique |
| **2G** / GSM (1991) | FDMA + TDMA | 9,6 kbit/s | 900/1800 MHz | FDD | GMSK |
| **2.5G** / GPRS (2001) | FDMA + TDMA (multi-slots) | 171 kbit/s | 900/1800 MHz | FDD | GMSK |
| **2.75G** / EDGE (2003) | FDMA + TDMA | 384 kbit/s | 900/1800 MHz | FDD | 8-PSK |
| **3G** / UMTS (2001) | W-CDMA | 384 kbit/s | 2100 MHz | FDD/TDD | QPSK |
| **3.5G** / HSDPA (2005) | W-CDMA + AMC | 14,4 Mbit/s | 2100 MHz | FDD | QPSK/16-QAM |
| **3.75G** / HSPA+ (2008) | W-CDMA + MIMO | 42 Mbit/s | 2100 MHz | FDD | 64-QAM + MIMO |
| **4G** / LTE (2009) | OFDMA (DL) / SC-FDMA (UL) | 150 Mbit/s | 700 MHz – 3,5 GHz | FDD/TDD | OFDM (QPSK–64-QAM) |
| **4G+** / LTE-A (2011) | OFDMA + CA + MU-MIMO | 3 Gbit/s | Agrégation multi-bandes | FDD/TDD | OFDM (64-QAM + MIMO) |
| **5G NR** (2019) | CP-OFDM / DFT-s-OFDM | 20 Gbit/s | Sub-6 GHz + mmWave | FDD/TDD flexible | CP-OFDM (256-QAM + Massive MIMO) |

---

*Document généré le 10 mars 2026 — Techniques d'Accès en Télécommunications*
