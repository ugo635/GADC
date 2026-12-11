package com.me.gadc;

import java.io.File;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<File> fichiers = args.length == 0
                ? List.of(Path.of(System.getProperty("user.home"), "Downloads", "station_meteo", "DonneesMeteo.class").toFile())
                : Arrays.stream(args).map(File::new).toList();

        for (Classe classe : new ImportFichiersClass().importation(fichiers)) {
            System.out.println(classe.getNom());
            classe.getAttributs().forEach((nom, type) -> System.out.println("  " + nom + " : " + type.getNom()));
            for (Methode methode : classe.getMethodes()) {
                String parametres = methode.getParametres().stream()
                        .map(Classe::getNom)
                        .collect(Collectors.joining(", "));
                String retour = methode.isConstructeur() ? "" : " : " + methode.getRetourne().getNom();
                System.out.println("  " + methode.getNom() + "(" + parametres + ")" + retour);
            }
        }
    }
}
