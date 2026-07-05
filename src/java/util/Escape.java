/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author piero.trentanove
 */
public class Escape {
    
    public Escape(){
        
    }
    
// Source - https://stackoverflow.com/a/61628600
// Posted by Dan, modified by community. See post 'Timeline' for change history
// Retrieved 2026-06-15, License - CC BY-SA 4.0

/**
 * escape()
 *
 * Escape a give String to make it safe to be printed or stored.
 *
 * @param s The input String.
 * @return The output String.
 **/
public static String escape(String s){
  return s
//          replace("\\", "\\\\")
//          .replace("\t", "\\t")
//          .replace("\b", "\\b")
//          .replace("\n", "\\n")
//          .replace("\r", "\\r")
//          .replace("\f", "\\f")
//          .replace("\'", "\\'")      // <== not necessary
//          .replace("\"", "\\\"")
//          //.replace("", "\"")
          .replace("'", "&apos;");
}


}
