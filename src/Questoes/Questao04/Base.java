package Questoes.Questao04;

import Questoes.Questao04.GeometryCalculator.AreaDoCirculo;
import Questoes.Questao04.GeometryCalculator.AreaDoRetangulo;
import Questoes.Questao04.GeometryCalculator.AreaDoTriangulo;

abstract class Base {
    public abstract class Shape{
        protected final String name;
        protected final String color;

        protected Shape(String name, String color) {
            this.name = name;
            this.color = color;
        }

        public abstract double calculateArea(AreaDoCirculo, AreaDoRetangulo, AreaDoTriangulo){

        }

        public abstract double calculatePerimeter(){

        }

        
        public final String getDescription(String nome, String color){
            System.out.println("A forma: " + nome + "/n" + "Sua cor: " + color);
            return nome;
        }


    }


}
