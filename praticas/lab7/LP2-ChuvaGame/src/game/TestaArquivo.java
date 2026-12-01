package game;

import java.io.File;
import java.util.Date;
import java.text.*;
class TestaArquivo {
public static void main (String args []) {
File f = new File ("C:\\Users\\Aluno\\Desktop\\LP2-ChuvaGame\\save.bin");
System.out.println ("Nome do arquivo: "+f.getName ());
System.out.println ("Caminho: "+f.getPath ());
//retorna diretório denotado pelo nome
System.out.println ("Caminho Absoluto: "+f.getAbsolutePath ());// consulta SO
System.out.println ("Diretório pai: "+f.getParent ());
System.out.println (f.exists() ? "existe":"não existe");
System.out.println (f.canWrite() ? "pode ser gravado":"não pode ser  gravado");
System.out.println (f.canRead() ? "pode ser lido":"não pode ser lido");System.out.println (f.isDirectory () ? "é diretório":"não é diretório");DateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
Date data = new Date (f.lastModified ());
System.out.println ("Ultima modificação do arquivo: "+df.format(data));System.out.println ("Tamanho do arquivo: "+f.length ()+ " bytes.");}
} // 