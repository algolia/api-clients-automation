import fsp from 'fs/promises';
import path from 'path';

import folderHash, { hashElement } from 'folder-hash';

import { exists } from './common.ts';

// folder-hash v6 defaults to base64url, keep base64 so hashes match the ones stored by v4.
const hashOptions = { ...folderHash.defaults, encoding: 'base64' as const };

function hashPath(target: string): Promise<string> {
  return new Promise((resolve, reject) => {
    void hashElement(path.basename(target), path.dirname(target), hashOptions, (err, result) => {
      if (err) {
        reject(err);
      } else if (result && typeof result === 'object' && 'hash' in result && typeof result.hash === 'string') {
        resolve(result.hash);
      } else {
        reject(new Error(`folder-hash returned no hash for ${target}`));
      }
    });
  });
}

export class Cache {
  folder: string;
  generatedFiles: string[];
  dependencies: string[];
  cacheFile: string;

  constructor({
    folder,
    generatedFiles,
    dependencies,
    cacheFile,
  }: {
    folder: string;
    generatedFiles: string[];
    dependencies: string[];
    cacheFile: string;
  }) {
    this.folder = folder;
    this.generatedFiles = generatedFiles;
    this.dependencies = dependencies;
    this.cacheFile = cacheFile;
  }

  async computeHash(): Promise<string> {
    let hash = '';

    for (const generatedFile of this.generatedFiles) {
      hash += await hashPath(`${this.folder}/${generatedFile}`);
    }

    for (const dependency of this.dependencies) {
      hash += await hashPath(`${this.folder}/${dependency}`);
    }

    return hash;
  }

  async hit(): Promise<boolean> {
    if (!(await exists(this.cacheFile))) {
      return false;
    }

    // hashElement throws when the folder is missing, we need to make sure it exists.
    for (const generatedFiles of this.generatedFiles) {
      if (!(await exists(`${this.folder}/${generatedFiles}`))) {
        return false;
      }
    }

    const storedHash = (await fsp.readFile(this.cacheFile)).toString();
    return storedHash === (await this.computeHash());
  }

  async store(): Promise<void> {
    await fsp.writeFile(this.cacheFile, await this.computeHash());
  }
}
