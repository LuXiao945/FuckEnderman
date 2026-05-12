package com.huiguolu;

import java.io.*;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Enderman {
    public static void main(String[] args) {
        // 初始化
        File file = new File(".\\bin\\fileaddress.txt");
        if (!file.exists()){
            initialize();
        }
        //读取bin文件夹配置文件
        String savetimes = null;
        try {
            char[] chs = new char[1024];
            int len;
            InputStreamReader savetimestxt = new InputStreamReader(new FileInputStream(".\\bin\\savetimes.txt"));
            while ((len = savetimestxt.read(chs))!=-1){
                savetimes = new String(chs,0,len);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        //创建定时器
        assert savetimes != null;
        final long timeInterval = Integer.parseInt(savetimes)* 1000L;
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                String fileaddress = null;
                String saveTheAddress = null;

                try {
                    char[] chs = new char[1024];
                    int len;
                    InputStreamReader fileaddresstxt = new InputStreamReader(new FileInputStream(".\\bin\\fileaddress.txt"));
                    InputStreamReader saveTheAddresstxt = new InputStreamReader(new FileInputStream(".\\bin\\saveTheAddress.txt"));


                    while ((len = saveTheAddresstxt.read(chs))!=-1){
                        saveTheAddress = new String(chs,0,len);
                    }
                    while ((len = fileaddresstxt.read(chs))!=-1){
                        fileaddress = new String(chs,0,len);
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
                while (true){
                    try {
                        copyFolder(new File(fileaddress), new File(saveTheAddress));
                        System.out.println("文件备份成功");
                    }catch (IOException e){
                        e.printStackTrace();
                    }

                    try {
                        Thread.sleep(timeInterval);
                    }catch (InterruptedException e){
                        e.printStackTrace();
                    }
                }
            }
        };
        Thread thread = new Thread(runnable);
        thread.start();
    }
    public static void initialize(){
        //创建bin文件夹
        File bins = new File(".\\bin");
        File b01 = new File(".\\bin\\fileaddress.txt");
        File b02 = new File(".\\bin\\saveTheAddress.txt");
        File b03 = new File(".\\bin\\savetimes.txt");

        try {
            if (!bins.exists()) {
                bins.mkdir();
                b01.createNewFile();
                b02.createNewFile();
                b03.createNewFile();

            }
        }catch (IOException e){
            e.printStackTrace();
        }
        //初始化
        System.out.println("欢迎使用FEM,请跟随提示完成程序初始化");
        System.out.println("请输入文件地址");
        Scanner fileaddress = new Scanner(System.in);
        String fileaddress1 = fileaddress.nextLine();

        System.out.println("请输入文件保存地址");
        Scanner saveTheAddress = new Scanner(System.in);
        String saveTheAddress1 = saveTheAddress.nextLine();
        System.out.println("请输入自动备份间隔时间,请输入纯数字,单位秒");
        Scanner savetimes = new Scanner(System.in);
        String savetimes1 = savetimes.nextLine();
        //写入文件
            try {
                FileOutputStream fileadress2 = new FileOutputStream("bin\\fileaddress.txt");
                fileadress2.write(fileaddress1.getBytes(StandardCharsets.UTF_8));
                fileadress2.close();



                FileOutputStream saveTheAddress2 = new FileOutputStream("bin\\saveTheAddress.txt");
                saveTheAddress2.write(saveTheAddress1.getBytes(StandardCharsets.UTF_8));
                saveTheAddress2.close();

                FileOutputStream savetimes2 = new FileOutputStream("bin\\savetimes.txt");
                savetimes2.write(savetimes1.getBytes(StandardCharsets.UTF_8));
                savetimes2.close();





            }catch (IOException e){
                e.printStackTrace();
            }
    }
    public static void copyFolder(File srcFile,File destFile) throws IOException {
        //判断是否为目录
        if (srcFile.isDirectory()){
            //在目的地目录下创建和数据源file名称一样的目录
            String srcFileName = srcFile.getName();
            File newFolder = new File(destFile,srcFileName);
            if (!newFolder.exists()){
                newFolder.mkdir();
            }
            //获取file目录下的所有文件的file数组
            File[] fileArray = srcFile.listFiles();
            //便利file数组获得每个file对象
            for (File file : fileArray){
                //file可能是文件获文件夹
                copyFolder(file,newFolder);
            }
        }else{
            //不是目录则直接复制
            File file = new File(destFile,srcFile.getName());
            copyfile(srcFile,file);
        }
    }
    public static void copyfile(File srcFile,File file) throws IOException{
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(file));
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream(srcFile));

        byte[] bys = new byte[1024];
        int len;
        while((len=bis.read(bys))!=-1){
            bos.write(bys,0,len);
        }
        bis.close();
        bos.close();
    }
}
