# Rich Text Editor Component Plugin - Build Instructions

This directory contains the frontend component plugin code for the Rich Text Editor. This plugin provides two components: `richTextField` and `richTextFieldWithTables`.

## Prerequisites

Before you can build or modify this component plugin, you need to install the required tools:

### 1. Install Node.js and npm
- Install Node.js (version 14 or higher recommended)
- npm will be installed automatically with Node.js

### 2. Install sail-tools CLI
The `sail-tools` CLI is required for building and testing Appian component plugins.

```bash
npm install -g sail-tools
```

## Project Structure

```
component-plugin/
├── appian-component-plugin.xml     # Plugin configuration
├── richTextField/                  # Rich Text Field component
│   └── v1/
│       ├── index.html             # Component entry point
│       ├── index.js               # Main component logic
│       ├── custom.css             # Component styles
│       ├── icon.svg               # Component icon
│       ├── quill.min.js           # Quill editor library
│       ├── quill.snow.css         # Quill editor styles
│       ├── i18n.js                # Internationalization
│       ├── fonts/                 # Font files
│       └── *.properties           # Localization files
├── richTextFieldWithTables/       # Rich Text Field with Tables component
│   └── v1/
│       ├── index.html             # Component entry point
│       ├── index.js               # Main component logic
│       ├── custom.css             # Component styles
│       ├── icon.svg               # Component icon
│       ├── summernote-bs5.js      # Summernote editor library
│       ├── summernote-bs5.min.css # Summernote editor styles
│       ├── bootstrap.min.css      # Bootstrap styles
│       ├── jquery-3.6.0.min.js    # jQuery library
│       ├── fonts/                 # Font files
│       └── *.properties           # Localization files
├── README.md                      # Original component documentation
├── BUILD_README.md                # This file - build instructions
└── screencast.gif                 # Demo animation
```

## Building the Component Plugin

### 1. Navigate to the component plugin directory
```bash
cd component-plugin
```

### 2. Initialize the project (if needed)
If this is the first time working with the component, you may need to initialize:
```bash
sail-tools init
```

### 3. Build the plugin
To build the component plugin ZIP file:
```bash
sail-tools build
```

This will create a ZIP file that can be deployed to your Appian environment.

### 4. Test locally
To test the component locally before deployment:
```bash
sail-tools test
```

This will start a local development server where you can test your component.

## Development Workflow

### Making Changes

1. **Edit component files**: Modify the JavaScript, CSS, or HTML files in the component directories
2. **Test locally**: Use `sail-tools test` to verify your changes
3. **Build**: Use `sail-tools build` to create the deployment package
4. **Deploy**: Upload the generated ZIP file to your Appian environment

### Key Files to Modify

- **index.js**: Main component logic and behavior
- **custom.css**: Component-specific styling
- **index.html**: Component HTML structure (rarely needs changes)
- **i18n.js**: Internationalization and localization
- ***.properties**: Localization text files

## Component Details

### Rich Text Field Component
- **Rule Name**: `richTextField`
- **Library**: Uses Quill.js rich text editor
- **Features**: Basic rich text editing with configurable formatting options

### Rich Text Field with Tables Component
- **Rule Name**: `richTextFieldWithTables`
- **Library**: Uses Summernote editor with Bootstrap
- **Features**: Rich text editing with table support and insertable items

## Deployment

1. Build the component using `sail-tools build`
2. Upload the generated ZIP file to your Appian environment via the Admin Console
3. Import the component plugin
4. The components will be available as `fn!richTextField` and `fn!richTextFieldWithTables`

## Troubleshooting

### Common Issues

1. **sail-tools command not found**
   - Ensure Node.js and npm are installed
   - Install sail-tools globally: `npm install -g sail-tools`

2. **Build fails**
   - Check that all required files are present
   - Verify the appian-component-plugin.xml is valid
   - Ensure you're in the correct directory

3. **Component doesn't work in IE11**
   - The IndentAttributor code may need transpilation for IE11 compatibility
   - Use Babel to transpile ES6+ code to ES5

### Getting Help

- Check the [Appian Community](https://community.appian.com/) for component plugin discussions
- Review the [Component Plugin Developer Guide](https://docs.appian.com/suite/help/latest/Component_Plug-ins.html)
- Examine the original repository: https://github.com/appian/rich-text-editor-plugin

## Additional Resources

- **Quill.js Documentation**: https://quilljs.com/docs/
- **Summernote Documentation**: https://summernote.org/
- **Appian Component Plugin SDK**: https://docs.appian.com/suite/help/latest/Component_Plug-ins.html
- **sail-tools Documentation**: https://www.npmjs.com/package/sail-tools

## Notes

- This component plugin supports Chrome, Firefox, Edge, Safari, and mobile browsers
- The plugin version is 1.16.0 as defined in appian-component-plugin.xml
- Both components support image upload functionality when connected to a Connected System
- The components include internationalization support for multiple languages
