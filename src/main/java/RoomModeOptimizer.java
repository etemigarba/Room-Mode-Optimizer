import  javax.imageio.*;
import  java.awt.Toolkit;
import 	java.awt.*;
import 	java.awt.List.*;
import 	java.awt.event.*;
import 	java.util.*;
import 	java.util.List.*;
import 	java.util.ArrayList;
import 	java.util.Arrays;
import 	java.util.Vector;
import 	java.util.Properties;
import 	java.util.Iterator;
import 	java.util.Set;
import 	java.util.Date;
import  java.util.TimerTask;
import 	java.io.*;
import 	java.text.*;
import 	javax.swing.*;
import 	javax.swing.text.*;
import 	javax.swing.event.*;
import	java.io.File;
import	java.io.IOException;
import  javax.swing.tree.*;
import  javax.swing.JList.*;
import  java.util.StringTokenizer;
import  java.awt.Cursor;
import  java.awt.geom.*;
import  java.awt.image.*;
import  java.awt.print.*;
import  java.awt.JobAttributes;
import  java.awt.geom.Point2D;
import  java.awt.font.*;
import  java.awt.FileDialog.*;
import  java.text.AttributedString;
import  java.net.*;
import  javax.swing.text.rtf.*;
import  javax.swing.text.html.*;
import  javax.swing.JEditorPane;
import  javax.swing.JOptionPane;
import  javax.swing.BorderFactory;
import  javax.swing.border.*;
import  javax.swing.filechooser.FileFilter;
import  java.util.Locale;
import  java.io.BufferedReader.*;
import  java.io.InputStreamReader.*;
import 	java.util.Hashtable;
import 	java.util.Enumeration;
import  javax.swing.table.*; 
import  java.util.zip.*; 
import  javax.swing.SwingUtilities;
import  javax.swing.UIManager.*;
//import  java.util.Timer;
//import	de.javasoft.plaf.synthetica.SyntheticaBlackEyeLookAndFeel;
//import de.javasoft.plaf.synthetica.SyntheticaStandardLookAndFeel;
//import com.birosoft.liquid.LiquidLookAndFeel;



public class RoomModeOptimizer extends JFrame implements ActionListener, ChangeListener{

private JTextField lengthTF;
private JTextField widthTF;
private JTextField heightTF;
private JComboBox<String> unitComboBox;
private DefaultTableModel modeTableModel;
private JTable modeTable;
private ModePainter modePainter = new ModePainter(modeTable);
private DefaultTableModel recommendTableModel;
private JTable recommendTable;
private JButton calculateButton;
private JButton upButton;
private JButton downButton;
private JButton deleteButton;
private JTextField totalBarsTF;
private JTextField barLengthTF;
private JTextField totalTimeTF;
private JButton loadButton;
private JButton saveButton;
private JButton closeButton;
private JButton helpButton;
private JButton aboutButton;
private Vector<Object> colNames;
private JTextArea commentsTA;
private int numberOfAxialModes =20;
private double firstModeLength = 0.0;
private double firstModeWidth = 0.0;
private double firstModeHeight = 0.0;

//contructor...
public RoomModeOptimizer (String applicationName){
super(applicationName);

Locale locale = Locale.US;
Locale.setDefault(locale);

//setting frame background image
setContentPane(new JLabel(new ImageIcon("background_image.jpg")));
setLayout(new BorderLayout());

Box allComponentsBox = new Box(BoxLayout.Y_AXIS);
getContentPane().add(allComponentsBox);
allComponentsBox.add(new JLabel("  "));

//top page image/logo
ImageIcon appLogo = new ImageIcon("rmo_logo.jpg");
Box appLogoBox = new Box(BoxLayout.X_AXIS);
//appLogoBox.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED, Color.gray,Color.black));  
//appLogoBox.setBorder(BorderFactory.createLineBorder(Color.black, 5));  
//appLogoBox.setBorder(BorderFactory.createEtchedBorder(Color.black, Color.gray));  

allComponentsBox.add(appLogoBox);
JLabel appLogoLabel = new JLabel(appLogo, SwingConstants.CENTER);
//appLogoLabel.setBackground(new Color(210, 210, 210));
appLogoBox.add(appLogoLabel);

allComponentsBox.add(new JLabel("  "));

Box inputBox = new Box(BoxLayout.X_AXIS);

TitledBorder inputBorder = BorderFactory.createTitledBorder("Room Dimensions");
inputBorder.setTitleColor(Color.WHITE);
//inputBox.setBorder(BorderFactory.createRaisedBevelBorder());
//inputBox.setBorder(BorderFactory.createEtchedBorder());
inputBox.setBorder(inputBorder);
allComponentsBox.add(inputBox);


JLabel unitLabel = new JLabel(" Unit:  ");
unitLabel.setForeground(Color.white);
inputBox.add(unitLabel);
unitComboBox = new JComboBox<String>();
inputBox.add(unitComboBox);
unitComboBox.addItem("Feet");
unitComboBox.addItem("Metre");
unitComboBox.setSelectedItem("Feet"); 
unitComboBox.addActionListener(this);
unitComboBox.setActionCommand("unit");
unitComboBox.setBackground(Color.BLACK);
unitComboBox.setRenderer(new DefaultListCellRenderer() {
    @Override
    public void paint(Graphics g) {
        setBackground(Color.BLACK);
        setForeground(Color.WHITE);
        super.paint(g);
    }
});
unitComboBox.setBorder(null);
//unitComboBox.setBorderPainted(false);
//unitComboBox.setContentAreaFilled(false);
unitComboBox.setOpaque(false);

//label.setForeground(Color.RED)

JLabel lengthLabel = new JLabel("   Length:  ");
lengthLabel.setForeground(Color.BLUE);
inputBox.add(lengthLabel);
lengthTF = new JTextField("0");
//lengthTF.setBackground(Color.LIGHT_GRAY);
lengthTF.setBackground(new Color(210, 210, 210));

inputBox.add(lengthTF);

JLabel widthLabel = new JLabel("   Width:  ");
widthLabel.setForeground(Color.GREEN);
inputBox.add(widthLabel);
widthTF = new JTextField("0");
widthTF.setBackground(new Color(210, 210, 210));
inputBox.add(widthTF);

JLabel heightLabel = new JLabel("   Height:  ");
heightLabel.setForeground(Color.RED);
inputBox.add(heightLabel);
heightTF = new JTextField("0");
heightTF.setBackground(new Color(210, 210, 210));
inputBox.add(heightTF);
allComponentsBox.add(new JLabel("  "));

Box tableBox = new Box(BoxLayout.X_AXIS);

allComponentsBox.add(tableBox);


Box modeBox = new Box(BoxLayout.Y_AXIS);
tableBox.add(modeBox);

TitledBorder modeBorder = BorderFactory.createTitledBorder("Axial Modes");
modeBorder.setTitleColor(Color.WHITE);
//modeBorder.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, Color.WHITE));
//modeBorder.setBorder(BorderFactory.createCompoundBorder());

modeBox.setBorder(modeBorder);

//JLabel modeLabel = new JLabel("Axial Modes");
//modeLabel.setForeground(Color.WHITE);
//modeBox.add(modeLabel);


colNames = new Vector<Object>();
colNames.add("Length (Hz)");
colNames.add("Width (Hz)");
colNames.add("Height (Hz)");
//colNames.add(heightLabel);



Vector<Object> defaultData =  getDefaultTableData(3,numberOfAxialModes);

modeTableModel = new DefaultTableModel(defaultData,colNames);
modeTable = new JTable(modeTableModel){
public boolean isCellEditable(int rowIndex, int vColIndex) {
return false;
}
};
modeTable.getTableHeader().setReorderingAllowed(false);
//modeTable.getModel().addTableModelListener(new PartTableChangedListener());
JScrollPane scrollpane = new JScrollPane(modeTable);
//scrollpane.setPreferredSize(new Dimension(250,350));
//scrollpane.setBackground(new Color(210, 210, 210));
modeBox.add(scrollpane );
modeTable.setBackground(new Color(210, 210, 210));
JTableHeader header = modeTable.getTableHeader();
      header.setBackground(Color.gray);
      //header.setForeground(Color.white);

tableBox.add(new JLabel("  "));

Box recommendBox = new Box(BoxLayout.Y_AXIS);
tableBox.add(recommendBox);

TitledBorder recommendBorder = BorderFactory.createTitledBorder("Optimized Room Dimensions");
recommendBorder.setTitleColor(Color.WHITE);
recommendBox.setBorder(recommendBorder);
//recommendBox.add(new JLabel("Recommended Ratios:"));

commentsTA = new JTextArea("...");
commentsTA.setEditable(false);
commentsTA.setLineWrap(true);
commentsTA.setWrapStyleWord(true); 
commentsTA.setBackground(new Color(210, 210, 210));
JScrollPane theScrollPane3 = new JScrollPane(commentsTA,JScrollPane.VERTICAL_SCROLLBAR_NEVER,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
theScrollPane3.setPreferredSize(new Dimension(170,5));
//recommendBox.add(new JScrollPane(theScrollPane3));


colNames = new Vector<Object>();
colNames.add("Length");
colNames.add("Width");
colNames.add("Height ");

Vector<Object> recommendDefaultData = getDefaultTableData(3,24);;

recommendTableModel = new DefaultTableModel(recommendDefaultData,colNames);
recommendTable = new JTable(recommendTableModel){
public boolean isCellEditable(int rowIndex, int vColIndex) {
return false;
}
};
recommendTable.getTableHeader().setReorderingAllowed(false);
//recommendTable.getModel().addTableModelListener(new PartTableChangedListener());
JScrollPane scrollpane2 = new JScrollPane(recommendTable);
scrollpane2.setPreferredSize(new Dimension(370,120));
recommendBox.add(scrollpane2);
recommendTable.setBackground(new Color(210, 210, 210));
header = recommendTable.getTableHeader();
      header.setBackground(Color.gray);
      //header.setForeground(Color.white);
//recommendTable.setVisible(false);
 



allComponentsBox.add(new JLabel("  "));
Box graphBox = new Box(BoxLayout.X_AXIS);

TitledBorder graphBorder = BorderFactory.createTitledBorder("Graph of Axial Modes");
graphBorder.setTitleColor(Color.WHITE);
graphBox.setBorder(graphBorder);


//modePainter = new ModePainter(modeTable);
JScrollPane scrollpane4 = new JScrollPane(modePainter);
scrollpane4.setPreferredSize(new Dimension(550,350));
//modeBox.add(scrollpane4);
modePainter.repaintMode(modeTable);

graphBox.add(scrollpane4);
allComponentsBox.add(graphBox);

allComponentsBox.add(new JLabel("  "));
Box controlBox = new Box(BoxLayout.X_AXIS);
//controlBox.add(Box.createHorizontalGlue());
allComponentsBox.add(controlBox);

inputBox.add(new JLabel("  "));
calculateButton = new JButton("", new ImageIcon(getClass().getResource("optimize.png")));
calculateButton.setBackground(Color.BLACK);
calculateButton.setBorder(null);
calculateButton.setBorderPainted(false);
calculateButton.setContentAreaFilled(false);
calculateButton.setOpaque(false);
calculateButton.addActionListener(this);
calculateButton.setActionCommand("calculate");
inputBox.add(calculateButton);

controlBox.add(new JLabel("   "));

helpButton = new JButton("", new ImageIcon(getClass().getResource("help.png")));
helpButton.setBackground(Color.BLACK);
helpButton.setBorder(null);
helpButton.setBorderPainted(false);
helpButton.setContentAreaFilled(false);
helpButton.setOpaque(false);
helpButton.addActionListener(this);
helpButton.setActionCommand("help");
controlBox.add(helpButton);


controlBox.add(new JLabel("   "));

aboutButton = new JButton("", new ImageIcon(getClass().getResource("about.png")));
aboutButton.setBackground(Color.BLACK);
aboutButton.setBorder(null);
aboutButton.setBorderPainted(false);
aboutButton.setContentAreaFilled(false);
aboutButton.setOpaque(false);
aboutButton.addActionListener(this);
aboutButton.setActionCommand("about");
controlBox.add(aboutButton);

controlBox.add(new JLabel("   "));

closeButton = new JButton("", new ImageIcon(getClass().getResource("close.png")));
closeButton.setBackground(Color.BLACK);
closeButton.setBorder(null);
closeButton.setBorderPainted(false);
closeButton.setContentAreaFilled(false);
closeButton.setOpaque(false);
closeButton.addActionListener(this);
closeButton.setActionCommand("close");
controlBox.add(closeButton);

allComponentsBox.add(new JLabel("  "));


//**** Frame Settings ***************
setSize (800, 700);
setVisible(true);

setFont(new Font("Tahoma", Font.PLAIN,20));

// Get the size of the screen
Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
    
// Determine the new location of the frame
int w = getSize().width;
int h = getSize().height;
int x = (dim.width-w)/2;
int y = (dim.height-h)/2;
    
// Move the frame
setLocation(x, y);

setResizable(false);
//setBackground(Color.DARK_GRAY.brighter());
////setBackground(frameBackground);
this.getContentPane().setBackground(Color.DARK_GRAY.darker());
repaint();

Image img = Toolkit.getDefaultToolkit().getImage("rmo_logo_icon.jpg");  
setIconImage(img); 

WindowListener windowCloser = new WindowAdapter (){
public void windowClosing (WindowEvent we){
//saveSettingsOnExit();
}// end windowClosing
};//end WindowAdapter
this.addWindowListener(windowCloser);


}//end constructor...

/* ********************* actionPerformed method ************************* */
public void actionPerformed(ActionEvent ae){
String actionStr = ae.getActionCommand();



if(actionStr.equals("calculate") ||actionStr.equals("unit")){
//System.out.println("actionStr "+actionStr);

//get unit
String unitStr = unitComboBox.getSelectedItem().toString();

try {
//get values...
String lengthStr = lengthTF.getText();
String widthStr = widthTF.getText();
String heightStr = heightTF.getText();

double lengthValue = Double.parseDouble(lengthStr);
double widthValue = Double.parseDouble(widthStr);
double heightValue = Double.parseDouble(heightStr);

if(lengthValue >=0 && widthValue >=0 && heightValue >=0){
if(unitStr.equals("Metre")){
// 1ft = 0.3048m

lengthValue = lengthValue/0.304;
widthValue = widthValue/0.304; 
heightValue = heightValue/0.304;
}//end if...


//System.out.println("heightValue  = "+heightValue);

axialModesCalculator(lengthValue, widthValue, heightValue);
modePainter.repaintMode(modeTable);

}else{
displayError("Input positive numbers only!", "Error - Invalid Value");

}//end else...

} catch (Exception e) {
//System.out.println("Exception e  = "+e);
displayError("Input numbers only!", "Error - Invalid Value");
}//end catch...



}//end if...



if(actionStr.equals("about")){
JPanel aboutPanel = new JPanel();
String str = "Room Mode Optimizer 3.0 \nProgrammer: E. J. Garba \nCopyright (c) 2005 - 2015\nEthereal Multimedia Technology Ltd.";
JTextArea aboutTextArea = new JTextArea(str);
//setHorizontalAlignment(JTextField.CENTER);

aboutTextArea.setBackground(new Color(210, 210, 210));
aboutTextArea.setEditable(false);
//aboutTextArea.setBackground(Color.LIGHT_GRAY);
aboutTextArea.setFont(new Font("Tahoma",Font.PLAIN,20));
aboutPanel.setBackground(new Color(210, 210, 210));
//aboutTextArea.setSize(500,100);
aboutTextArea.setAlignmentX(CENTER_ALIGNMENT);

aboutPanel.setAlignmentX(CENTER_ALIGNMENT);
aboutPanel.setPreferredSize(new Dimension(350, 260));

ImageIcon appLogo = new ImageIcon("rmo_logo.jpg");
aboutPanel.add(new JLabel(appLogo));
aboutPanel.add(aboutTextArea);

JEditorPane aboutTextPane = new JEditorPane("text/html","");
aboutTextPane.setEditable(false);
aboutTextPane.setFont(new Font("Tahoma",Font.PLAIN,20));
//aboutTextPane.setText("<html><body> <a href='http://ethereal-multimedia.com'>" + "<FONT style="BACKGROUND-COLOR: yellow"> www.ethereal-multimedia.com</FONT></a></body></html>");
aboutTextPane.setText("<html><body> <a href='http://ethereal-multimedia.com'>" + "www.ethereal-multimedia.com</a></body></html>");
aboutTextPane.setBackground(new Color(210, 210, 210));
aboutTextPane.addHyperlinkListener(new HyperlinkListener() {
public void hyperlinkUpdate(HyperlinkEvent e) {
	if (e.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
		//System.out.println("Open browser: " + e.getURL());
                openWebpage(e.getURL()); 
	}//if...
    }//hyperlinkUpdate...
});

aboutPanel.add(aboutTextPane);

JOptionPane.showMessageDialog(this,aboutPanel,"About Room Mode Optimizer 3.0",JOptionPane.PLAIN_MESSAGE);
}//end if...

if(actionStr.equals("close")){

int returnValue2 = JOptionPane.showConfirmDialog(this,"Do you want to close this application?","Close Application",JOptionPane.YES_NO_OPTION);
if(returnValue2 == JOptionPane.YES_OPTION){
//System.out.println("close... ");
setDefaultCloseOperation(EXIT_ON_CLOSE);
System.exit(0);
}//end if...
}//end if...

if(actionStr.equals("help")){
new displayHTML("help.htm");
}//end if...



}//end method action performed...


public static void openWebpage(URI uri) {
    Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
    if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
        try {
            desktop.browse(uri);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}//openWebpage...

public static void openWebpage(URL url) {
    try {
        openWebpage(url.toURI());
    } catch (URISyntaxException e) {
        e.printStackTrace();
    }
}//openWebpage...


public Vector<Object> getRecommendedRatioData(){
Vector<Object> rowData = new Vector<Object>();
Vector<Object> data = new Vector<Object>();

rowData.add("1"); rowData.add("1.14"); rowData.add("1.39");
data.add(rowData);
rowData = new Vector<Object>();

rowData.add("1"); rowData.add("1.26"); rowData.add("1.59");
data.add(rowData);
rowData = new Vector<Object>();

rowData.add("1"); rowData.add("1.28"); rowData.add("1.54");
data.add(rowData);
rowData = new Vector<Object>();

rowData.add("1"); rowData.add("1.30"); rowData.add("1.90");
data.add(rowData);
rowData = new Vector<Object>();

rowData.add("1"); rowData.add("1.40"); rowData.add("1.90");
data.add(rowData);
rowData = new Vector<Object>();

rowData.add("1"); rowData.add("1.50"); rowData.add("2.10");
data.add(rowData);
rowData = new Vector<Object>();

rowData.add("1"); rowData.add("1.50"); rowData.add("2.50");
data.add(rowData);
rowData = new Vector<Object>();

rowData.add("1"); rowData.add("1.60"); rowData.add("2.33");
data.add(rowData);
rowData = new Vector<Object>();

return data;
}//end method getRecommendedRatioData...

public Vector<Object> getDefaultTableData(int numCols, int numRows){
Vector<Object> rowData = new Vector<Object>();
Vector<Object> data = new Vector<Object>();

for(int i=0;i<numRows;i++){
for(int j=0;j<numCols;j++){
rowData.add("0");
}//end for...
data.add(rowData);
rowData = new Vector<Object>();
}//end for...

return data;
}//end method getDefaultTableData...


//create a serializing method...
public void serializer(Object objectToSerialize, String fileNameStr){

File fileName = new File(fileNameStr);

try{
BufferedOutputStream buffer = new BufferedOutputStream(new FileOutputStream(fileName),256000);
Deflater def = new Deflater();
GZIPOutputStream zipObject = new GZIPOutputStream(buffer){
{ def.setLevel(Deflater.BEST_COMPRESSION);
}
}; 
ObjectOutputStream out = new ObjectOutputStream(zipObject);
out.reset();
out.writeObject(objectToSerialize);
out.flush();
out.close();
}//end try
catch(Exception e){
JTextArea errorTA = new JTextArea(e+"!",300,100);
errorTA.setEditable(false);
errorTA.setLineWrap(true);
errorTA.setWrapStyleWord(true); 
JScrollPane theScrollPane = new JScrollPane(errorTA,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
theScrollPane.setPreferredSize(new Dimension(300,100));
JOptionPane.showMessageDialog(this,theScrollPane,"Error - 241",JOptionPane.ERROR_MESSAGE);
}//end catch...
}//end serializer method... 

//create a deserializing method...
public Object deserializer(String fileNameStr){
File fileName = new File(fileNameStr);
long fileLen = fileName.length();
Object obj = null;

try{
BufferedInputStream buffer = new BufferedInputStream(new FileInputStream(fileName),256000);
GZIPInputStream zipObject = new GZIPInputStream(buffer);
ObjectInputStream in = new ObjectInputStream(zipObject); 
obj = in.readObject();
in.close();
}//end try
catch(Exception e){
JTextArea errorTA = new JTextArea(e+"!",300,100);
errorTA.setEditable(false);
errorTA.setLineWrap(true);
errorTA.setWrapStyleWord(true); 
JScrollPane theScrollPane = new JScrollPane(errorTA,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
theScrollPane.setPreferredSize(new Dimension(300,100));
JOptionPane.showMessageDialog(this,theScrollPane,"Error - 241",JOptionPane.ERROR_MESSAGE);
}//end catch...
return obj;
}//end deserializer method...



public void stateChanged(ChangeEvent e){
String changeStr = e.getSource().toString();
//System.out.println("changeStr "+changeStr);
//analyzer();
}//end method sc...

// this is an inner class for file filtering
public class FileFormats extends javax.swing.filechooser.FileFilter {
public String fileFormat ="";

public FileFormats(String fileFormat2){
fileFormat = fileFormat2;
}//end constructor

public boolean accept(File file) {
String filename = file.getName();

return filename.endsWith(fileFormat);
}
public String getDescription() {
return "*"+fileFormat;
}
}//end class DatabaseFileFormats



public void displayError(String errorMsg, String errorTitle){
JOptionPane.showMessageDialog(this, errorMsg,errorTitle,JOptionPane.ERROR_MESSAGE);
}//end method displayError...

public void roomDimensionsOptimizer(int rowIndex, double recommendedLengthRatio, double recommendedWidthRatio, double recommendedHeightRatio, double firstModeLength,double firstModeWidth, double firstModeHeight){

 //rowData.add("1"); rowData.add("1.14"); rowData.add("1.39");
   
   
   DecimalFormat df1 = new DecimalFormat("0.00");
   
   double lengthTextFieldValue = Double.parseDouble(lengthTF.getText());
   double widthTextFieldValue = Double.parseDouble(widthTF.getText());
   double heightTextFieldValue = Double.parseDouble(heightTF.getText());

   double ratioMultiplier = lengthTextFieldValue/lengthTextFieldValue;    

//Length as refential dimension...
   recommendTable.setValueAt(df1.format(lengthTextFieldValue*recommendedLengthRatio).toString(),rowIndex+0,0);
   recommendTable.setValueAt(df1.format(lengthTextFieldValue*recommendedWidthRatio).toString(),rowIndex+0,1);
   recommendTable.setValueAt(df1.format(lengthTextFieldValue*recommendedHeightRatio).toString(),rowIndex+0,2);
   
//Width as refential dimension...
   recommendTable.setValueAt(df1.format(widthTextFieldValue*recommendedLengthRatio).toString(),rowIndex+1,0);
   recommendTable.setValueAt(df1.format(widthTextFieldValue*recommendedWidthRatio).toString(),rowIndex+1,1);
   recommendTable.setValueAt(df1.format(widthTextFieldValue*recommendedHeightRatio).toString(),rowIndex+1,2);

//Height as refential dimension...
   recommendTable.setValueAt(df1.format(heightTextFieldValue*recommendedLengthRatio).toString(),rowIndex+2,0);
   recommendTable.setValueAt(df1.format(heightTextFieldValue*recommendedWidthRatio).toString(),rowIndex+2,1);
   recommendTable.setValueAt(df1.format(heightTextFieldValue*recommendedHeightRatio).toString(),rowIndex+2,2);

}//roomDimensionsOptimizer...

public void axialModesCalculator(double length, double width, double height){


if(length>0){
firstModeLength = 1130/(length*2);
}//end if...

if(width>0){
firstModeWidth = 1130/(width*2);
}//end if...

if(height>0){
firstModeHeight = 1130/(height*2);
}//end if...

//System.out.println("firstModeHeight "+firstModeHeight);

DecimalFormat df1 = new DecimalFormat("0.00");
//String rawValueStr = df1.format(firstModeLength*(i+1)).toString();

for(int i=0;i<numberOfAxialModes;i++){
modeTable.setValueAt(df1.format(firstModeLength*(i+1)).toString(),i,0);
modeTable.setValueAt(df1.format(firstModeWidth*(i+1)).toString(),i,1);
modeTable.setValueAt(df1.format(firstModeHeight*(i+1)).toString(),i,2);

}//end for;


if(firstModeLength >0.0 && firstModeWidth >0.0 && firstModeHeight >0.0){
//find this ratio:
double heightRatio = firstModeLength/firstModeHeight;
double widthRatio = firstModeLength/firstModeWidth;
double lengthRatio = firstModeLength/firstModeLength;


//System.out.println("heightRatio "+heightRatio);

commentsTA.setText("This Ratio (LWH) = "+df1.format(lengthRatio)+": "+df1.format(widthRatio)+": "+df1.format(heightRatio));
commentsTA.append("\nThis Volume: "+df1.format(length*width*height));

//get optimal dimensions...Ratio: 1, 1.14, 1.39
roomDimensionsOptimizer(0,1, 1.14, 1.39, firstModeLength, firstModeWidth, firstModeHeight);

//get optimal dimensions...Ratio: 1, 1.26, 1.59
roomDimensionsOptimizer(3,1, 1.26, 1.59, firstModeLength, firstModeWidth, firstModeHeight);

//get optimal dimensions...Ratio: 1, 1.28, 1.54
roomDimensionsOptimizer(6,1, 1.28, 1.54, firstModeLength, firstModeWidth, firstModeHeight);

//get optimal dimensions...Ratio: 1, 1.30, 1.90
roomDimensionsOptimizer(9,1, 1.30, 1.90, firstModeLength, firstModeWidth, firstModeHeight);

//get optimal dimensions...Ratio: 1, 1.40, 1.90
roomDimensionsOptimizer(12,1, 1.40, 1.90, firstModeLength, firstModeWidth, firstModeHeight);

//get optimal dimensions...Ratio: 1, 1.50, 2.10
roomDimensionsOptimizer(15,1, 1.50, 2.10, firstModeLength, firstModeWidth, firstModeHeight);

//get optimal dimensions...Ratio: 1, 1.50, 2.50
roomDimensionsOptimizer(18,1, 1.50, 2.50, firstModeLength, firstModeWidth, firstModeHeight);

//get optimal dimensions...Ratio: 1, 1.60, 2.33
roomDimensionsOptimizer(21,1, 1.60, 2.33, firstModeLength, firstModeWidth, firstModeHeight);


}//end if...

}//end method axialModesCalculator...


public class ModePainter extends JPanel{
private JTable table;

public ModePainter(JTable table){
getContentPane().setLayout(new BorderLayout());
this.table = table;
setBackground(Color.GRAY);
//setSize(500,100);
repaint();
//setVisible(true);
}//end constructor ModePainter...

public void repaintMode(JTable table){
this.table = table;
setBackground(Color.GRAY);
//setSize(500,100);
repaint();
}//end method repaintMode...

public void paintComponent(Graphics g) {
super.paintComponent(g);

//repaint();

int numberOfRows = table.getRowCount();
//get maximum mode value...
double maxLengthMode = Double.parseDouble(table.getValueAt(numberOfRows-1,0).toString());
double maxWidthMode = Double.parseDouble(table.getValueAt(numberOfRows-1,1).toString());
double maxHeightMode = Double.parseDouble(table.getValueAt(numberOfRows-1,2).toString());

double maxMode = maxLengthMode;
if(maxWidthMode>maxMode){
maxMode = maxWidthMode;
}//end if...

if(maxHeightMode>maxMode){
maxMode = maxHeightMode;
}//end if...


//****
//set the bar width[thickness]...
int barWidth = 5;
//set the gap between bars...
int gap = 10;
//*****

Graphics2D g2d = (Graphics2D)g;
int margin = 20;
g2d.setFont(new Font("Tahoma",Font.BOLD,17));

g2d.setColor(Color.BLUE);
g2d.drawString("Length:",margin-5,25);

g2d.setColor(Color.GREEN);
g2d.drawString("Width:",margin-5,50);

g2d.setColor(Color.RED);
g2d.drawString("Height:",margin-5,75);

int graphLength = 650;
int graphHeight = 100;
int graphOrigin = 80;

g2d.setColor(Color.WHITE);
g2d.drawLine(graphOrigin,margin,graphOrigin,graphHeight);//y-axis line...
g2d.drawLine(graphOrigin,graphHeight,graphOrigin+graphLength,graphHeight);//x-axis line...
g2d.setFont(new Font("Tahoma",Font.BOLD,9));
//g2d.drawString("0",graphOrigin,graphHeight+15);
g2d.drawString("KHz",graphOrigin+graphLength+15,graphHeight);
g2d.drawString("xxxxxx",graphOrigin+graphLength+15,graphHeight+60);


double xPositionUnit = (double)graphLength/(double)numberOfAxialModes;
//System.out.println("xPositionUnit = "+xPositionUnit);

double xValueUnit = (double)maxMode/(double)numberOfAxialModes;
//System.out.println("xValueUnit = "+xValueUnit);

double xPositionRatio = xPositionUnit/xValueUnit;

double multiplier = 45;


if(maxMode>0){


for(int i=0;i<=numberOfAxialModes;i++){
int xValue = (int)(xValueUnit*i);
//System.out.println("xValue = "+xValue);

int xPosition = (int)(xPositionUnit*i);
//System.out.println("xPosition = "+xPosition);

double kiloValue = (double)xValue/1000;
DecimalFormat df1 = new DecimalFormat("0.00");

g2d.drawString(""+df1.format(kiloValue),graphOrigin+xPosition-10,graphHeight+15);//x-axis values...
g2d.drawLine(graphOrigin+xPosition,margin,graphOrigin+xPosition,graphHeight);//major x-axis graph lines...
}//end for...


for(int i=0;i<numberOfAxialModes*2;i++){
int xPosition = (int)(xPositionUnit*i);
g2d.drawLine(graphOrigin+(xPosition/2),margin,graphOrigin+(xPosition/2),graphHeight);//minor x-axis graph lines...
}//end for...


for(int i=0;i<numberOfAxialModes;i++){

//length...
double lengthPosition = Double.parseDouble(modeTable.getValueAt(i,0).toString())*xPositionRatio;
//System.out.println("lengthPosition = "+lengthPosition);
g2d.setColor(Color.BLUE);
g2d.setFont(new Font("Tahoma",Font.BOLD,18));
g2d.drawString("|",graphOrigin+(int)lengthPosition-5,25);

//width...
double widthPosition = Double.parseDouble(modeTable.getValueAt(i,1).toString())*xPositionRatio;
g2d.setColor(Color.GREEN);
g2d.drawString("|",graphOrigin+(int)widthPosition-5,50);

//height...
double heightPosition = Double.parseDouble(modeTable.getValueAt(i,2).toString())*xPositionRatio;
g2d.setColor(Color.RED);
g2d.drawString("|",graphOrigin+(int)heightPosition-5,75);

}//end for...

//*********Length Axial Modes Augmenter*************//
axialModesAugmenter(maxMode, xPositionRatio, graphOrigin, 0, 25, Color.BLUE, g2d);
 
//*********Width Axial Modes Augmenter*************//
axialModesAugmenter(maxMode, xPositionRatio, graphOrigin, 1, 50, Color.GREEN, g2d);

//*********Height Axial Modes Augmenter*************//
axialModesAugmenter(maxMode, xPositionRatio, graphOrigin, 2, 75, Color.RED, g2d);


}//end if...

}//end paintComponent

}//end class ModePainter

public void axialModesAugmenter(double maxMode, double xPositionRatio, int graphOrigin, int colIndex, int yPosition, Color modeColor, Graphics2D g2d){

int augmentedModeIndex = numberOfAxialModes-1;

double firstModeValue = Double.parseDouble(modeTable.getValueAt(0,colIndex).toString());
//System.out.println("firstModeValue = "+firstModeValue);

double lastModeValue = Double.parseDouble(modeTable.getValueAt(numberOfAxialModes-1,colIndex).toString());
//System.out.println("lastModeValue = "+lastModeValue);

double augmentedModeValue = lastModeValue;

while(augmentedModeValue<maxMode){

double xPosition = augmentedModeValue*xPositionRatio;
g2d.setColor(modeColor);
g2d.setFont(new Font("Tahoma",Font.BOLD,18));
g2d.drawString("|",graphOrigin+(int)xPosition-5,yPosition);

augmentedModeIndex = ++augmentedModeIndex;
//System.out.println("augmentedModeIndex = "+augmentedModeIndex);

augmentedModeValue = firstModeValue*(augmentedModeIndex);
//System.out.println("augmentedModeValue = "+augmentedModeValue);

}//end while...

}//


public class displayHTML extends JFrame implements HyperlinkListener{
private JEditorPane editorPane;
private URL url;        

public displayHTML(String str){
super("Contents");

try {
        File fileStr = new File(str);
          url = getClass().getResource(str);
        //URL url = fileStr.toURI().toURL();
         //URL url = fileStr.toURL(); //deprecated...
        ////System.out.println("URL ="+url);       
       editorPane = new JEditorPane(url);
       editorPane.setEditable(false);
        editorPane.addHyperlinkListener(this); 

        getContentPane().add(new JScrollPane(editorPane), BorderLayout.CENTER);
     } catch (IOException e) {
     //System.out.println("Error1 "+e);
   }//end catch...


setSize(Toolkit.getDefaultToolkit().getScreenSize());//set window size to fullscreen...
//setSize (600,670);
setResizable(false);

setVisible(true);
editorPane.setFont(new Font("Tahoma", Font.PLAIN,20));

}//end constructor  

/*
public void hyperlinkUpdate(HyperlinkEvent event) {
    if (event.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
      try {
        editorPane.setPage(event.getURL());
        editorPane.setFont(new Font("Tahoma", Font.PLAIN,20));

      } catch(IOException ioe) {
        // Some warning to user
       //System.out.println("Error1 "+ioe);
      }
    }
  }// hyperlinkUpdate...
*/

public void hyperlinkUpdate(HyperlinkEvent event) {

HyperlinkEvent.EventType type = event.getEventType();
    final URL url = event.getURL();
    if (type == HyperlinkEvent.EventType.ENTERED) {
      //System.out.println("URL: " + url);
    } else if (type == HyperlinkEvent.EventType.ACTIVATED) {
      //System.out.println("Activated");
      Runnable runner = new Runnable() {
        public void run() {
          // Retain reference to original
          Document doc = editorPane.getDocument();
          try {
            editorPane.setPage(url);
          } catch (IOException ioException) {
            //System.out.println("Error URL: " + ioException);
            //JOptionPane.showMessageDialog(this,"Error following link", "Invalid link", JOptionPane.ERROR_MESSAGE);
            editorPane.setDocument(doc);
          }
        }
      };
      SwingUtilities.invokeLater(runner);
    }
  }// hyperlinkUpdate...

}//end class displayHTML 


public static void main(String args[]){



try {
 for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                UIManager.setLookAndFeel(info.getClassName());
               break;
             }
      }//for...
} catch(Exception e) {
      System.out.println("Error setting Java LAF: " + e);
}//end catch...


new RoomModeOptimizer ("Room Mode Optimizer  3.0");
}//end method main

}//end class RoomModeOptimizer...