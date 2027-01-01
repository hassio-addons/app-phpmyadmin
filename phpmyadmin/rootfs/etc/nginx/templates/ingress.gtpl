server {
    listen {{ .interface }}:{{ .port }} default_server;

    include /etc/nginx/includes/server_params.conf;

    # Home Assistant compresses for the browser, and would unpack this first.
    gzip off;

    allow   172.30.32.2;
    deny    all;

    location ~ \.php$ {
        fastcgi_pass backend;
        fastcgi_read_timeout 3610;
        fastcgi_split_path_info ^(.+\.php)(/.+)$;
        fastcgi_index index.php;
        fastcgi_param SCRIPT_FILENAME $document_root$fastcgi_script_name;
        include /etc/nginx/includes/fastcgi_params.conf;
    }
}
