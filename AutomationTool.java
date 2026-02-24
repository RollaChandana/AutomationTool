package automationCheckingTool;

import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import java.util.ArrayList;
public class FileUpdate {
	public static void main(String[] args) throws IOException {
		long startTime=System.currentTimeMillis();
		String ApplicationPath="C:\\Users\\rolla\\eclipse-workspace\\Methods\\src\\Method1\\Method2.java";
		Path startPath=Paths.get(ApplicationPath);
		try(Stream<Path>pathStream=Files.walk(startPath)){
			Iterator<Path>iterator=pathStream.iterator();
			while(iterator.hasNext()) {
				Path path=iterator.next();
				String fileName=path.toAbsolutePath().toString();
				if(fileName!=null&& fileName.contains(".java")) {
				try {List<String>newLines=new ArrayList<>();
				boolean lineFlag=false;
				for(String line:Files.readAllLines(Paths.get(fileName),StandardCharsets.UTF_8)) {
					if(line!=null&&(line.trim().startsWith("//")||line.trim().startsWith("/*")||line.trim().startsWith("/**")
							&&line.trim().endsWith("*/"))){
						System.out.println("<==BF line==>"+line);
						line="";
						System.out.println("<==Af line==>+line");
						
						newLines.add(line);}
						else if(line.trim().startsWith("//")||line.trim().startsWith("/*")||line.trim().startsWith("/**")
								&&line.trim().endsWith("*/")) {
							System.out.println("<==MLCI==>"+line);
							line="";
							lineFlag=true;
							 }else if(lineFlag&&(!line.trim().startsWith("/*")||!line.trim().startsWith("/**")&&line.trim().endsWith("*/"))){
							 
								System.out.println("<==MLC3==>"+line);
								line ="";
								
							 }else if(!lineFlag&&line!=null&&line.trim()!=""&&(line.contains("logger.info")||line.contains("logger.info")||line.contains("System.out.println")||line.contains("logger.debug")||line.contains("logger.debug")
									 ||line.contains("logger.fatal")||line.contains("logger.fatal"))){
								 if(line!=null&&(line.contains("System.out.println"))) {
									 line=line.replace("System.out.println","logger.info");
									 //newLines.add(line);
								 if(line.contains("\"+")||line.contains("\"+")){
									 System.out.println("<==BF line==>"+line);
								 }if(line!=null&&(line.contains("System.out.println"))){
									 line=line.replace("System.out.println", "logger info");
									 //newLines.add(line);
									 
								 }
								 		 }
							 }
                }
				} catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
}
}		
