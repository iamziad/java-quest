class Filename {
    String fullpath;
    char pathSeparator, extensionSeparator;

    Filename(String fullpath, char pathSeparator, char extensionSeparator) {
        this.fullpath = fullpath;
        this.pathSeparator = pathSeparator;
        this.extensionSeparator = extensionSeparator;
    }

    // /home/ziad/index.html -> html
    String extension() {
        int dot = fullpath.lastIndexOf(extensionSeparator);
        if (dot == -1) {
            return "";
        }
        return fullpath.substring(dot + 1);
    }

    // /home/ziad/index.html -> index
    String filename() {
        int sep = fullpath.lastIndexOf(pathSeparator);
        int dot = fullpath.lastIndexOf(extensionSeparator);
        if (dot == -1) {
            return fullpath.substring(sep + 1);
        }
        return fullpath.substring(sep + 1, dot);
    }

    // /home/ziad/index.html -> /home/ziad
    String path() {
        int sep = fullpath.lastIndexOf(pathSeparator);
        return fullpath.substring(0, sep);
    }
}
