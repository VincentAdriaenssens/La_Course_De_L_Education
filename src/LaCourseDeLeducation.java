import extensions.File;
import extensions.CSVFile;

class laCourseDeLeducation extends Program{

  final String NOM_RESSOURCES = "ressources";
  final String ENTETE = "ascii-entete.txt";
  final String REGLE = "ascii-regle.txt";
  final String FIN = "ascii-fin.txt";
  final String NOM_CSV = "Question";
  final String CSV = ".csv";
  final String SAUVEGARDE = "sauvegarde.txt";
  //final String DIFFICULTE = ;
  final int NB_QUESTIONS = 60;
  int cptA = -1;
  int cptF = 15;
  int cptG = 30;
  int cptH = 45;
  int cptPoint = 0;
  int cptQuestion = 0;
  int valeurDeplacement = 0;

  void algorithm(){
    afficherAscii("./"+NOM_RESSOURCES+"/"+ENTETE);
    print("Choisir un nom d'utilisateur : ");
    String nomJoueur = readString();
    print ("Choisir une option : ");
    int saisi = readInt();
    while(saisi > 3 || saisi < 1){
      choixEcranTitre(saisi);
      print("Choisir une option : ");
      saisi = readInt();
    }
    while(etatPartie(saisi)){
      println();
      afficherAscii("./"+NOM_RESSOURCES+"/"+REGLE);
      println();
      char[] plateauDeJeu = (plateau(NB_QUESTIONS));
      println(toString(plateauDeJeu));
      Question[] mesQuestions = initialiser();
      int cptPoint = 0;
      int cptQuestion = 0;
      boolean estPasFini = true;
        while(valeurDeplacement <= 59 && estPasFini == true){
          int valeurDe = lancerDe();
          if(questionCasePossible(plateauDeJeu,valeurDeplacement,valeurDe) == false){
            afficherAscii("./"+NOM_RESSOURCES+"/"+FIN);
            println("Vous avez "+cptPoint+" points ! Pour "+cptQuestion+" questions !");
            break;
          }else{
            int valQuest = typeQuestion(plateauDeJeu,valeurDeplacement+valeurDe);
            println(toStringQuestion(mesQuestions[valQuest]));
            print("Selectioner une réponse : ");
            int reponse = readInt();
          while(reponse > 3 || reponse < 1){
            println(toStringQuestion(mesQuestions[valQuest]));
            print("Selectioner une réponse : ");
            reponse = readInt();
          }
          if(mesQuestions[valQuest].correct == reponse-1){
            println("\nBonne reponse !\n");
            cptPoint ++;
            cptQuestion ++;
            valeurDeplacement =  deplacement(plateauDeJeu, valeurDe)%length(plateauDeJeu);
            plateauDeJeu = changementPlateau(plateauDeJeu, valeurDeplacement ,valeurDe);
            println(toString(plateauDeJeu));
          }else{
            println("\nMauvaise reponse !\n");
            println("Vous n'avancez pas...");
            println(toString(plateauDeJeu));
            cptQuestion ++;
          }
        }
        saisi = 3;
      }
      estPasFini = false;
    }
  }

  boolean questionCasePossible(char []plateau, int valeurActuelle, int valeurDe){
    return valeurActuelle + valeurDe < length(plateau)-1;
  }

  String toStringQuestion(Question question){
    int idx = 0;
    String chaine = question.enonce + " ";
    for(int i = 0; i < 3; i++){
      idx = idx + 1;
      chaine = chaine + idx +". "+ question.reponse[i] + "  ";
    }
    return chaine;
  }

  String toString(char[] tab){
    String chaine = "";
    for(int i = 0; i < length(tab); i++){
      chaine = chaine  +"[ "+ tab[i]+" ]";
    }
    return chaine;
  }

  char [] plateau (int nbCase){
    char [] tab = new char[nbCase];
    for(int i = 0; i < nbCase; i++){
      tab [i] = (randomQuestionMat());
    }
    tab [0] = '@';
    tab [nbCase-1] = '#';
    return tab;
  }

  Question [] initialiser(){
    String name = "./ressources/"+NOM_CSV+CSV;
    CSVFile csv = loadCSV(name, ',');
    Question [] questions = new Question[NB_QUESTIONS];
    int idxL = 0;
    int idxC = 0;
    String enonce;
    String[] reponses;
    for(int ligneQ = 0; ligneQ < NB_QUESTIONS; ligneQ ++){
      enonce = getCell(csv,ligneQ,0);
      reponses = new String[] {getCell(csv, ligneQ, 1), getCell(csv, ligneQ, 2),getCell(csv, ligneQ, 3)};
      //shuffle avant de créer la question
      questions[ligneQ] = shuffle(newQuestion(enonce, reponses));

    }
    return questions;
  }

  void afficherAscii(String cheminFichier){ //Fonction qui permet d'affcher de l'ascii art
    File fichier = newFile (cheminFichier);
    for(int i = 0; i < nbLignes(cheminFichier); i++){
      String ligne = readLine(fichier);
      println(ligne);
    }
  }

  Question newQuestion(String enonce, String[] reponse){
    Question question = new Question ();
    question.enonce = enonce;
    question.reponse = reponse;
    question.correct = 0;
    return question;
  }

  int nbLignes(String cheminFichier){ //Fonction qui permet de lire les lignes d'un document
    int cpt = 0;
    File fichier = newFile (cheminFichier);
    while(ready(fichier)){
      String lireLigne = readLine(fichier);
      cpt ++;
    }
    return cpt;
  }

  int random(int min, int max){
    return (int)(min + random()*max);
  }
  

  String[] permuterReponseFausse (String [] tab, int pos2){
    String tmp = tab[0];
    tab[0] = tab[pos2];
    tab[pos2]= tmp;
    return tab;
  }

  Question shuffle(Question question){
    int changement = random(0,3);  
    question.reponse = permuterReponseFausse(question.reponse, changement);
    question.correct = changement;
    return question;
  }

  void choixEcranTitre(int saisi){
    if(saisi == 1){
      etatPartie (1);
    }else if(saisi == 2){
      clearScreen();
    }else if(saisi == 3){
      clearScreen();
    }else{
      println("Mauvaise option");
    }
  }

  char randomQuestionMat (){
    char mat = ' ';
    double aleamatiere = 0;
    aleamatiere =  random() * 4;
    aleamatiere = (int)aleamatiere;
    if(aleamatiere == 0){
      mat = 'A';
      return mat;
    }else if(aleamatiere == 1){
      mat = 'F';
      return mat;
    }else if(aleamatiere == 2){
      mat = 'G';
      return mat;
    }else if(aleamatiere == 3){
      mat = 'H';
      return mat;
    }
    return mat;
  }

  boolean etatPartie(int saisi){
    int saisiUti = saisi;
    if(saisiUti == 1){
      return true;
    }else if(saisiUti == 2){
      return false;
    }else if(saisiUti == 3){
      return false;
    }else{
      return false;
    }
  }

  int deplacement (char [] plateau, int nbrDeplacement){
      valeurDeplacement = valeurDeplacement + nbrDeplacement;
      if(valeurDeplacement == 60){
        valeurDeplacement = valeurDeplacement-1;
      }
      if(valeurDeplacement > length(plateau)){
        valeurDeplacement = valeurDeplacement-length(plateau);
      }
      plateau[valeurDeplacement] = '@';
      return valeurDeplacement;
    }
    
  int lancerDe (){     
    println("Appuyer sur Entrée pour lancer le de : ");
    readString();
    double valeurDe =  random(1,6);
    println("Vous avez fait "+(int)valeurDe+ " !");
    return (int)valeurDe;
  }

  char [] changementPlateau (char[] plateau, int valeurDe2, int valeurDe1){
    char vide = ' ';
    plateau[valeurDe2-valeurDe1] = vide;
    return plateau;
  }

  int typeQuestion (char [] mat, int idx){
    char val = mat[idx];
    if(val == 'A'){
      cptA += 1;
      return cptA;
    }
    if(val == 'F'){
      cptF += 1;
      return cptF;
    }
    if(val == 'G'){
      cptG += 1;
      return cptG;
    }
    if(val == 'H'){
      cptH += 1;
      return cptH;
    }
  return 0;
  }

  /******
  *Test*
  *****/

 void testEtatPartie(){
    assertTrue(etatPartie(1));
    assertFalse(etatPartie(2));
    assertFalse(etatPartie(3));
    assertFalse(etatPartie(4));
 }

 void testTypeQuestion(){
    char[] tab = new char[]{'A','G','A','H','F'};
    assertEquals(0,typeQuestion(tab,2));
    assertEquals(31,typeQuestion(tab,1));
    assertEquals(46,typeQuestion(tab,3));
    assertEquals(16,typeQuestion(tab,4));
 }

 void testDeplacment(){
  char[] tab = new char[]{'A','G','A','H','F','A','G','A','H','F','A','G','A','H','F'};
  assertEquals(6,deplacement(tab,6));
  assertEquals(5,deplacement(tab,5));
  assertEquals(10,deplacement(tab,10));
 }
}