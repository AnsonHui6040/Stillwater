import java.nio.file.*;
import java.util.*;
import net.fabricmc.mappingio.*;
import net.fabricmc.mappingio.format.MappingFormat;
import net.fabricmc.mappingio.tree.MemoryMappingTree;
import net.fabricmc.mappingio.adapter.*;
class Maps {
 public static void main(String[] args)throws Exception {
  Path dir=Path.of(args[0]);
  var tree=new MemoryMappingTree();
  MappingReader.read(dir.resolve("inter.tiny"),tree);
  MappingReader.read(dir.resolve("mojang.txt"),new MappingSourceNsSwitch(new MappingNsRenamer(tree,Map.of("source","named","target","official")),"target"));
  System.out.println(tree.getSrcNamespace()+" "+tree.getDstNamespaces());
  try(var writer=MappingWriter.create(dir.resolve("map.tiny"),MappingFormat.TINY_2_FILE)){
    tree.accept(new MappingNsCompleter(writer,Map.of("named","intermediary","intermediary","official")));
  }
 }
}
