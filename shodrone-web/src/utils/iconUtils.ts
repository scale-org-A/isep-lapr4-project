import React from 'react';
import { IconType } from 'react-icons';

/**
 * Utility function to safely create React elements from react-icons
 * This resolves the TypeScript error: "Argument of type 'IconType' is not assignable to parameter of type..."
 * 
 * @param icon The icon component from react-icons
 * @param props Props to pass to the icon component
 * @returns React element with the icon
 */
export function createIconElement(icon: IconType, props?: React.SVGAttributes<SVGElement>) {
  return React.createElement(icon as React.ComponentType<React.SVGAttributes<SVGElement>>, props);
}
