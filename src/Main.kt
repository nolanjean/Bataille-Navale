fun main() {
    print("Mise en place des jeux \n")
    print("Joueur 1 \n")
    print("Combien de bataux pour cette partie : ")

    var nbatau1= readln().toInt() //initialisation de la boucle
    val count1 = nbatau1
    //afficher la grille du joueur 1
    val grilldepart1=createGrill1()
    for (ligne in grilldepart1) {
        println(ligne.joinToString(" "))
    }
    nbatau1-=1
    while (nbatau1>0){
        nbatau1-=1
        ajoutbateau1(grilldepart1)
        //nbatau1-=1
    }
    val grilltableau1=ajoutbateau1(grilldepart1)
    //affiche la grill + batau
    for (ligne in grilltableau1) {
        println(ligne.joinToString(" "))
    }


    print("---------------------------------\n")
    print("Joueur 2\n")
    print("Combien de bataux pour cette partie : ")
    var nbatau2= readln().toInt() //initialisation de la boucle
    val count2=nbatau2
    //afficher la grille du joueur 2
    val grilldepart=createGrill2()
    for (ligne in grilldepart) {
        println(ligne.joinToString(" "))
    }
    nbatau2-=1
    while (nbatau2>0){
        nbatau2-=1
        ajoutbateau2(grilldepart)
    }
    val grilltableau2=ajoutbateau2(grilldepart)
    //affiche la grill + batau
    for (ligne in grilltableau2) {
        println(ligne.joinToString(" "))
    }
    // mise en place de l'attack

    // attaque de depart

    // Joueur 1
    print("---------------------------------\n")
    print("Joueur 1\n")
    val diffgrill2 = diffGrill2()
    val layout2 = attack1(grilltableau2, diffgrill2)
    for (ligne in layout2) {
        println(ligne.joinToString(" "))
    }
    val compteur2= compteur2(layout2,count2)
    print("il reste tant de bataux : $compteur2 \n")
    if (compteur2==0){
        print("gagné joueur 1")
        return //
    }

    // Joueur 2
    print("---------------------------------\n")
    print("Joueur 2\n")
    val diffgrill1 = diffGrill1()
    val layout1 = attack2(grilltableau1, diffgrill1)
    for (ligne in layout1) {
        println(ligne.joinToString(" "))
    }
    val compteur1= compteur1(layout1,count1)
    print("il reste tant de bataux : $compteur1 \n")
    if (compteur1==0){
        print("gagné joueur 2")
        return //
    }
    while (true) {
        print("---------------------------------\n")
        // Joueur 1
        print("Joueur 1\n")
        val grilleaffichage2= attack1(grilltableau2, layout2)
        for (ligne in grilleaffichage2) {
            println(ligne.joinToString(" "))
        }
        val compteur2= compteur1(layout2,count2)
        print("il reste tant de bataux : $compteur2 \n")
        if (compteur2==0){
            print("gagné joueur 1")
            return //
        }

        //Joueur 2
        print("---------------------------------\n")
        print("Joueur 2\n")
        val grilleaffichage1= attack2(grilltableau1, layout1)
        for (ligne in grilleaffichage1) {
            println(ligne.joinToString(" "))
        }
        val compteur1= compteur1(layout1,count1)
        print("il reste tant de bataux : $compteur1 \n")
        if (compteur1==0){
            print("gagné joueur 2")
            return //
        }
    }
}
fun createGrill1(): Array<Array<String>> {
    var i = 1
    var tab= arrayOf(   //génération de la grill
        arrayOf("_","A","B","C","D","E","F","G","H","I","J"),
    )
    while (i<=10){
        val newtab = (arrayOf("$i","~","~","~","~","~","~","~","~","~","~"))
        tab += newtab
        i+=1
    }
    return tab
}
fun createGrill2(): Array<Array<String>>{
    var i = 1
    var tab= arrayOf(   //génération de la grill
        arrayOf("_","A","B","C","D","E","F","G","H","I","J"),
    )
    while (i<=10){
        val newtab = (arrayOf("$i","~","~","~","~","~","~","~","~","~","~"))
        tab += newtab
        i+=1
    }
    return tab
}
fun ajoutbateau1(grill: Array<Array<String>>):Array<Array<String>>{
    val alphabet= mutableMapOf("A" to 1,"B" to 2,"C" to 3,"D" to 4,"E" to 5,"F" to 6,"G" to 7,"H" to 8,"I" to 9,"J" to 10)
    print("Quelle ligne veut tu mettre ton bateau : ")  // ajout des bâteau
    val ligneplacement=secuInt()
    print("Quelle colonne veut tu mettre ton bateau : ")
    val colonneplacement = secuStr()
    val chiffre = alphabet[colonneplacement]!!
    grill[ligneplacement!!][chiffre]= "B"
    return grill

}
fun ajoutbateau2(grill: Array<Array<String>>):Array<Array<String>>{
    val alphabet= mutableMapOf("A" to 1,"B" to 2,"C" to 3,"D" to 4,"E" to 5,"F" to 6,"G" to 7,"H" to 8,"I" to 9,"J" to 10)
    print("Quelle ligne veut tu mettre ton bateau : ")  // ajout des bâteau
    val ligneplacement=secuInt()
    print("Quelle colonne veut tu mettre ton bateau : ")
    val colonneplacement = readln().trim().uppercase()
    val chiffre = alphabet[colonneplacement]!!
    grill[ligneplacement!!][chiffre]="B"
    return grill

}
fun diffGrill1(): Array<Array<String>>{
    var i = 1
    var tab= arrayOf(   //génération de la grill
        arrayOf("_","A","B","C","D","E","F","G","H","I","J"),
    )
    while (i<=10){
        val newtab = (arrayOf("$i","~","~","~","~","~","~","~","~","~","~"))
        tab += newtab
        i+=1
    }
    return tab
}
fun diffGrill2(): Array<Array<String>>{
    var i = 1
    var tab= arrayOf(   //génération de la grill
        arrayOf("_","A","B","C","D","E","F","G","H","I","J"),
    )
    while (i<=10){
        val newtab = (arrayOf("$i","~","~","~","~","~","~","~","~","~","~"))
        tab += newtab
        i+=1
    }
    return tab
}
fun attack2(grilltableau1: Array<Array<String>>,tableaudif:Array<Array<String>>): Array<Array<String>>{
    val alphabet= mutableMapOf("A" to 1,"B" to 2,"C" to 3,"D" to 4,"E" to 5,"F" to 6,"G" to 7,"H" to 8,"I" to 9,"J" to 10)
    print("Quelle ligne veut tu attaquer un bateau : ")  // ajout des bâteau
    val ligne=secuInt()
    print("Quelle colonne veut tu attaquer un bateau : ")
    val colonne = secuStr()
    val chiffre = alphabet[colonne]!!
    if (grilltableau1[ligne!!][chiffre]=="B") {
        tableaudif[ligne][chiffre] = "X"
    }
    else{
        tableaudif[ligne][chiffre]="0"
    }
    return tableaudif
}
fun attack1(grilltableau2: Array<Array<String>>,tableaudif:Array<Array<String>>): Array<Array<String>>{
    val alphabet= mutableMapOf("A" to 1,"B" to 2,"C" to 3,"D" to 4,"E" to 5,"F" to 6,"G" to 7,"H" to 8,"I" to 9,"J" to 10)
    print("Quelle ligne veut tu attaquer un bateau : ")  // ajout des bâteau
    val ligne=secuInt()
    print("Quelle colonne veut tu attaquer un bateau : ")
    val colonne = secuStr()
    val chiffre = alphabet[colonne]!!
    if (grilltableau2[ligne!!][chiffre]=="B"){
        tableaudif[ligne][chiffre]="X"
    }
    else{
        tableaudif[ligne][chiffre]="0"
    }
    return tableaudif
}
fun compteur1(tableauaffichage: Array<Array<String>>,count1: Int): Int{
    var compteur = count1
    for (ligne in tableauaffichage){
        for(element in ligne){
            if (element=="X"){
                compteur -=1
            }
        }
    }
    return compteur
}
fun compteur2(tableauaffichage: Array<Array<String>>,count2: Int): Int{
    var compteur = count2
    for (ligne in tableauaffichage){
        for(element in ligne){
            if (element=="X"){
                compteur -= 1
            }
        }
    }
    return compteur
}
fun secuInt(): Int?{
    while (true) {
        val ligneplacement = readlnOrNull()?.toIntOrNull()
        if (ligneplacement in 1..10) {
            return ligneplacement // Retourne le chiffre si valide
        } else {
            println("Entrée invalide. Veuillez entrer un chiffre entre 1 et 10.")
        }
    }
}
fun secuStr(): String {
    while (true) {
        val colonneplacement = readlnOrNull()?.uppercase() // Lit l'entrée et met en majuscule

        if (colonneplacement != null && colonneplacement.length == 1 && colonneplacement in "A".."J") {
            return colonneplacement // Assigne la valeur à la variable
        } else {
            println("Entrée invalide. Veuillez entrer une lettre entre A et J.")
        }
    }
}