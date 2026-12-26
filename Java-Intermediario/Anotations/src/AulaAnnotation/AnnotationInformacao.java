package AulaAnnotation;

@interface AnnotationInformacao {

    String autor();
    int    aulaEADNumero();
    String website() default "https://www.proway.com.br";
}

    class DeprecatedTeste{
    void visualizar(){
        System.out.println("metodo visualizar");
    }
    @Deprecated
    void exibir(){
        System.out.println("metodo exibir");
    }
}

