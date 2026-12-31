#import "CDVSpinnerDialog.h"

@implementation CDVSpinnerDialog {
    UIView *overlay;
    NSString *callbackId;
    BOOL isFixed;
}

- (void)show:(CDVInvokedUrlCommand *)command
{
    [self removeOverlay];
    callbackId = command.callbackId;
    isFixed = [[command argumentAtIndex:2] boolValue];

    UIView *parent = self.viewController.view;
    overlay = [[UIView alloc] initWithFrame:parent.bounds];
    overlay.autoresizingMask = UIViewAutoresizingFlexibleWidth | UIViewAutoresizingFlexibleHeight;
    overlay.backgroundColor = [UIColor colorWithWhite:0 alpha:[[command argumentAtIndex:3] floatValue]];
    overlay.accessibilityViewIsModal = YES;
    [overlay addGestureRecognizer:[[UITapGestureRecognizer alloc] initWithTarget:self action:@selector(overlayTapped)]];

    UIActivityIndicatorView *wheel = [[UIActivityIndicatorView alloc] initWithActivityIndicatorStyle:UIActivityIndicatorViewStyleLarge];
    wheel.color = [UIColor whiteColor];
    wheel.translatesAutoresizingMaskIntoConstraints = NO;
    [wheel startAnimating];
    [overlay addSubview:wheel];

    UILabel *label = [[UILabel alloc] init];
    label.text = [command argumentAtIndex:1] ?: [command argumentAtIndex:0];
    label.textColor = [UIColor colorWithRed:[[command argumentAtIndex:4] floatValue]
                                      green:[[command argumentAtIndex:5] floatValue]
                                       blue:[[command argumentAtIndex:6] floatValue]
                                      alpha:0.85];
    label.textAlignment = NSTextAlignmentCenter;
    label.numberOfLines = 0;
    label.translatesAutoresizingMaskIntoConstraints = NO;
    [overlay addSubview:label];

    [NSLayoutConstraint activateConstraints:@[
        [wheel.centerXAnchor constraintEqualToAnchor:overlay.centerXAnchor],
        [wheel.centerYAnchor constraintEqualToAnchor:overlay.centerYAnchor],
        [label.topAnchor constraintEqualToAnchor:wheel.bottomAnchor constant:12],
        [label.centerXAnchor constraintEqualToAnchor:overlay.centerXAnchor],
        [label.widthAnchor constraintLessThanOrEqualToAnchor:overlay.widthAnchor constant:-40]
    ]];
    [parent addSubview:overlay];
}

- (void)hide:(CDVInvokedUrlCommand *)command
{
    [self removeOverlay];
    [self.commandDelegate sendPluginResult:[CDVPluginResult resultWithStatus:CDVCommandStatus_OK] callbackId:command.callbackId];
}

- (void)overlayTapped
{
    if (!isFixed) {
        [self removeOverlay];
        return;
    }
    CDVPluginResult *result = [CDVPluginResult resultWithStatus:CDVCommandStatus_OK];
    [result setKeepCallbackAsBool:YES];
    [self.commandDelegate sendPluginResult:result callbackId:callbackId];
}

- (void)removeOverlay
{
    if (!overlay) {
        return;
    }
    [overlay removeFromSuperview];
    overlay = nil;
    // Makes the web view forget the callback without calling it.
    [self.commandDelegate sendPluginResult:[CDVPluginResult resultWithStatus:CDVCommandStatus_NO_RESULT] callbackId:callbackId];
}

@end
