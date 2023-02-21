import com.dropbox.core.DbxDownloader;
import com.dropbox.core.DbxException;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.*;
import com.dropbox.core.v2.users.FullAccount;

import java.io.*;

import static JSP.Constants.FILE_PATH;


class BaseDBApiImplementation {

    public static DbxClientV2 client = null;

    static void init() throws DbxException {
        final DbxRequestConfig config = DbxRequestConfig.newBuilder("LW24").build();
        client = new DbxClientV2(config, "sl.BIM6KvgmFr64NMOpPviG-ls05GRH10-2oXWxRd06oywapwnEaXTcCA9c8XPj9Eoqr4LRT0em7-wk7NZ4U0HqTY12YzNvYeE0bzDPPgrJ3ZUkjzguVZOEsw-tL-_53yy7ZFBWbLY");
        FullAccount account = client.users().getCurrentAccount();
        System.out.println("INIT - Account Info:\n" + account.getName().getDisplayName());
    }

    static void createDirectory(final String dirName) throws DbxException {
        final CreateFolderResult folderResult = client.files().createFolderV2(dirName);
    }

    static void download(final String path) throws DbxException, IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        DbxDownloader<FileMetadata> downloader = client.files().download(path);

        FileOutputStream outputStream = null;
        File outputFile = new File("C:\\Program Files\\Java\\apache-tomcat-9.0.62\\webapps\\manager\\Dropbox\\Hello Dropbox.txt");
        try {
            outputStream = new FileOutputStream(outputFile);
            client.files().download(path, null).download(outputStream);
        } catch (DbxException | IOException ex) {
            System.out.println(ex);
        }

        try { downloader.download(out); }
        catch (IOException e) { e.printStackTrace(); }
        finally { downloader.close(); }

        Metadata actual = downloader.getResult();

        System.out.println(actual.getName());
        System.out.println(out);

    }

    static void upload(final String from, final String to) throws IOException, DbxException {
        final FileInputStream is = new FileInputStream(from);
        client.files().uploadBuilder(to).withMode(WriteMode.ADD).uploadAndFinish(is);
    }

    static void copyFile(final String from, final String to) throws DbxException {
        client.files().copyV2(from, to);
    }

    static  void delete(final String path) throws DbxException {
        client.files().deleteV2(path);
    }
}
