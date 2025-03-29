import java.awt.*;
class IconExample {     
IconExample(){     
Frame f=new Frame();     
Image icon = Toolkit.getDefaultToolkit().getImage("C:\\Users\\hp\\Desktop\\project\\airline system\\New Folder\\real\\src\\Airplane.jpg");    
f.setIconImage(icon);    
f.setLayout(null);     
f.setSize(400,400);     
f.setVisible(true);     
}
public static void main(String args[]){     
new IconExample();     
}     
}