package com.edu.uptc.config;

import java.io.IOException;
import java.io.FileInputStream;
import java.util.Properties;
import java.util.Objects;

public class Config {
	
	private static Config config;
	
	private String pathFiles;
	private String pathXML;
	private String pathJSON;
	
	private Properties properties;
	
	public Config() {
		this.properties=new Properties();
		try(FileInputStream enter=new FileInputStream("resources/config/appconfig.properties")){
			properties.load(enter);
			this.pathFiles = properties.getProperty("path.files");
			this.pathXML = properties.getProperty("path.xml");
			this.pathJSON = properties.getProperty("path.json");
			
		}catch(IOException e){
			System.err.println("no se encuentra la ruta del archivo");
		}
	}
	
	public static Config getInstance() {
		if(Objects.isNull(config)) {
			config=new Config();		
		}
		return config;
	}

	public String getPathFiles() {
		return pathFiles;
	}

	public void setPathFiles(String pathFiles) {
		this.pathFiles = pathFiles;
	}

	public String getPathXML() {
		return pathXML;
	}

	public void setPathXML(String pathXML) {
		this.pathXML = pathXML;
	}

	public String getPathJSON() {
		return pathJSON;
	}

	public void setPathJSON(String pathJSON) {
		this.pathJSON = pathJSON;
	}

	
	
	
	
	

}
