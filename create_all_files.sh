#!/bin/bash

# Create all necessary directories
mkdir -p app/src/main/java/com/screentime/tracker/{viewmodel,ui/{splash,permission,main,detail,settings,block},adapter,service,utils}
mkdir -p app/src/main/res/{layout,values,drawable,mipmap-hdpi,mipmap-mdpi,mipmap-xhdpi,mipmap-xxhdpi,mipmap-xxxhdpi}

echo "Directory structure created successfully!"
echo "Project is ready for development."
echo "Please refer to CREATE_REMAINING_FILES.md for implementation details."

