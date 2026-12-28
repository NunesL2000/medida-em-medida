import java.util.*;
public class Conversor {
 static double convert(String cat,String from,String to,double v) {
  if(!Double.isFinite(v)) throw new IllegalArgumentException("Valor inválido");
  if(cat.equals("temperatura")) {
   if(!List.of("C","F","K").contains(from)||!List.of("C","F","K").contains(to)) throw new IllegalArgumentException("Unidade inválida");
   double c=from.equals("C")?v:from.equals("F")?(v-32)*(5.0/9.0):v-273.15;
   if(c < -273.15-1e-10) throw new IllegalArgumentException("Abaixo do zero absoluto");
   double result=to.equals("C")?c:to.equals("F")?c*(9.0/5.0)+32:c+273.15;
   if(!Double.isFinite(result)) throw new IllegalArgumentException("Resultado inválido");
   return result;
  }
  Map<String,Map<String,Double>> m=Map.of("comprimento",Map.of("m",1.,"km",1000.,"mi",1609.344,"ft",0.3048),"peso",Map.of("kg",1.,"g",.001,"lb",.45359237),"volume",Map.of("L",1.,"mL",.001,"gal",3.785411784),"velocidade",Map.of("m/s",1.,"km/h",1./3.6,"mph",.44704));
  var units=m.get(cat); if(units==null||!units.containsKey(from)||!units.containsKey(to)) throw new IllegalArgumentException("Categoria ou unidade inválida");
  double r=v*units.get(from)/units.get(to); if(!Double.isFinite(r)) throw new IllegalArgumentException("Resultado inválido"); return r;
 }
 public static void main(String[] args) { try { if(args.length!=4) throw new IllegalArgumentException("Uso: categoria origem destino valor"); System.out.println(convert(args[0],args[1],args[2],Double.parseDouble(args[3]))); } catch(Exception e) {System.err.println(e.getMessage()); System.exit(1);} }
}
