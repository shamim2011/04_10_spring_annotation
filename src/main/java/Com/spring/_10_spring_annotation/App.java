package Com.spring._10_spring_annotation;

import org.springframework.context.support.ClassPathXmlApplicationContext;



public class App 
{
    public static void main( String[] args )
    {
    	// Instructing spring framwork to start its activity
    	ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("spring.cfg.xml");
    	
    	
    	University unobj=(University)ctx.getBean("univ");
    	System.out.println(unobj);
    }
}
