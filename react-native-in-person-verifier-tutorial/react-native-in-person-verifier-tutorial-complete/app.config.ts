import type { ConfigContext, ExpoConfig } from "expo/config";

export default ({ config }: ConfigContext): ExpoConfig => ({
	...config,
	name: "rn-mdocs-verifier-sample-app",
	slug: "rn-mdocs-verifier-sample-app",
	version: "1.0.0",
	orientation: "portrait",
	icon: "./assets/icon.png",
	userInterfaceStyle: "light",
	ios: {
		bundleIdentifier: "global.mattr.learn.rnmdocsverifiersampleapp",
		infoPlist: {
			NSCameraUsageDescription: "This app uses the camera to scan QR codes.",
			NSBluetoothAlwaysUsageDescription:
				"This app uses Bluetooth to communicate with verifiers or holders.",
			NSBluetoothPeripheralUsageDescription:
				"This app uses Bluetooth to communicate with verifiers or holders.",
		},
	},
	android: {
		package: "global.mattr.learn.rnmdocsverifiersampleapp",
		adaptiveIcon: {
			foregroundImage: "./assets/adaptive-icon.png",
			backgroundColor: "#ffffff",
		},
	},
	plugins: [
		[
			"expo-splash-screen",
			{
				image: "./assets/splash.png",
				resizeMode: "contain",
				backgroundColor: "#ffffff",
			},
		],
		"./withMobileCredentialAndroidVerifierSdk",
		[
			"expo-build-properties",
			{
				android: {
					minSdkVersion: 24,
					compileSdkVersion: 36,
					targetSdkVersion: 34,
					kotlinVersion: "2.1.20",
				},
			},
		],
		[
			"expo-camera",
			{
				cameraPermission: "Allow $(PRODUCT_NAME) to access your camera",
			},
		],
	],
});
